package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.text.Text;

/** A remeasurement rollup. Its code is unique within a tenant. */
public final class RemeasurementRollup {
    private final String code;
    private final String title;
    private final double floorValue;
    private final int retries;
    private final int windowDays;
    private final double ceiling;
    private final int graceDays;
    private RemeasurementRollupStatus status;

    public RemeasurementRollup(
            String code,
            String title,
            double floorValue,
            int retries,
            int windowDays,
            double ceiling,
            int graceDays,
            RemeasurementRollupStatus status) {
        this.code = code;
        this.title = title;
        this.floorValue = floorValue;
        this.retries = retries;
        this.windowDays = windowDays;
        this.ceiling = ceiling;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getRetries() {
        return retries;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public RemeasurementRollupStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RemeasurementRollupStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == RemeasurementRollupStatus.REJECTED;
            }
            case REJECTED -> {
                return next == RemeasurementRollupStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netExposure() {
        return Math.round(floorValue * (double) windowDays * 100.0) / 100.0;
    }

    public RemeasurementRollup copy() {
        return new RemeasurementRollup(code, title, floorValue, retries, windowDays, ceiling, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
