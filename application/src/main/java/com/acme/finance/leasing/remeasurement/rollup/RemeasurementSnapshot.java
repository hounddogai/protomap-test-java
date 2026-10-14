package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.text.Text;

/** A remeasurement snapshot as the remeasurement team keeps it. */
public final class RemeasurementSnapshot {
    private final String code;
    private final String name;
    private final int graceDays;
    private final double ratio;
    private final double score;
    private final int valueDate;
    private final String title;
    private final String region;
    private RemeasurementSnapshotStatus status;

    public RemeasurementSnapshot(
            String code,
            String name,
            int graceDays,
            double ratio,
            double score,
            int valueDate,
            String title,
            String region,
            RemeasurementSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.graceDays = graceDays;
        this.ratio = ratio;
        this.score = score;
        this.valueDate = valueDate;
        this.title = title;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getRatio() {
        return ratio;
    }

    public double getScore() {
        return score;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getTitle() {
        return title;
    }

    public String getRegion() {
        return region;
    }

    public RemeasurementSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RemeasurementSnapshotStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == RemeasurementSnapshotStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == RemeasurementSnapshotStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == RemeasurementSnapshotStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "remeasurement snapshot", code);
    }

    public double adjustedExposure() {
        return Math.round(((double) graceDays - (double) valueDate) * 100.0) / 100.0;
    }

    public RemeasurementSnapshot copy() {
        return new RemeasurementSnapshot(code, name, graceDays, ratio, score, valueDate, title, region, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
