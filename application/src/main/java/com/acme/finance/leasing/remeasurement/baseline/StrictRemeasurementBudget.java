package com.acme.finance.leasing.remeasurement.baseline;

import com.acme.finance.kit.text.Text;

/** One strict remeasurement budget, with what the planners need to act on it. */
public final class StrictRemeasurementBudget {
    private final String code;
    private final String name;
    private final double floorValue;
    private final String timezone;
    private final double score;
    private final int tenorDays;
    private StrictRemeasurementBudgetStatus status;

    public StrictRemeasurementBudget(
            String code,
            String name,
            double floorValue,
            String timezone,
            double score,
            int tenorDays,
            StrictRemeasurementBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.floorValue = floorValue;
        this.timezone = timezone;
        this.score = score;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getScore() {
        return score;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public StrictRemeasurementBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(StrictRemeasurementBudgetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictRemeasurementBudgetStatus next) {
        switch (status) {
            case NEW -> {
                return next == StrictRemeasurementBudgetStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == StrictRemeasurementBudgetStatus.DONE || next == StrictRemeasurementBudgetStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictRemeasurementBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict remeasurement budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netExposure() {
        return Math.round(floorValue * score * 100.0) / 100.0;
    }

    public StrictRemeasurementBudget copy() {
        return new StrictRemeasurementBudget(code, name, floorValue, timezone, score, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
