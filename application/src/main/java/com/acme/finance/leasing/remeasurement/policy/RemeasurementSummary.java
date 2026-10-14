package com.acme.finance.leasing.remeasurement.policy;

import com.acme.finance.kit.text.Text;

/** A remeasurement summary. Its code is unique within a tenant. */
public final class RemeasurementSummary {
    private final String code;
    private final String title;
    private final double score;
    private final double floorValue;
    private final boolean visible;
    private final int sequence;
    private int version;
    private final int graceDays;
    private final int priority;
    private RemeasurementSummaryStatus status;

    public RemeasurementSummary(
            String code,
            String title,
            double score,
            double floorValue,
            boolean visible,
            int sequence,
            int version,
            int graceDays,
            int priority,
            RemeasurementSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.score = score;
        this.floorValue = floorValue;
        this.visible = visible;
        this.sequence = sequence;
        this.version = version;
        this.graceDays = graceDays;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getScore() {
        return score;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getSequence() {
        return sequence;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getPriority() {
        return priority;
    }

    public RemeasurementSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RemeasurementSummaryStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == RemeasurementSummaryStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == RemeasurementSummaryStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedLoad() {
        return Math.round(((double) graceDays - score) * 100.0) / 100.0;
    }

    public RemeasurementSummary copy() {
        return new RemeasurementSummary(
                code,
                title,
                score,
                floorValue,
                visible,
                sequence,
                version,
                graceDays,
                priority,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
