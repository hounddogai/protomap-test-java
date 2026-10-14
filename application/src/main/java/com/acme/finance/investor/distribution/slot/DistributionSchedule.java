package com.acme.finance.investor.distribution.slot;

import com.acme.finance.kit.text.Text;

/** The record of a distribution schedule and its current status. */
public final class DistributionSchedule {
    private String code;
    private String name;
    private final double floorValue;
    private final int windowDays;
    private String currency;
    private DistributionScheduleStatus status;

    public DistributionSchedule(
            String code,
            String name,
            double floorValue,
            int windowDays,
            String currency,
            DistributionScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.floorValue = floorValue;
        this.windowDays = windowDays;
        this.currency = currency;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public DistributionScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DistributionScheduleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == DistributionScheduleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(DistributionScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "distribution schedule", code);
    }

    public double projectedExposure() {
        return Math.round((floorValue + (double) windowDays) * 100.0) / 100.0;
    }

    public DistributionSchedule copy() {
        return new DistributionSchedule(code, name, floorValue, windowDays, currency, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
