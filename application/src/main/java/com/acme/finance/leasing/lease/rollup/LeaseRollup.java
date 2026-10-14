package com.acme.finance.leasing.lease.rollup;

import com.acme.finance.kit.text.Text;

/** The record of a lease rollup and its current status. */
public final class LeaseRollup {
    private final String code;
    private String name;
    private final int quantity;
    private double exposure;
    private int durationMinutes;
    private double minimum;
    private LeaseRollupStatus status;

    public LeaseRollup(
            String code,
            String name,
            int quantity,
            double exposure,
            int durationMinutes,
            double minimum,
            LeaseRollupStatus status) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
        this.exposure = exposure;
        this.durationMinutes = durationMinutes;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setDurationMinutes(int durationMinutes) {
        this.durationMinutes = durationMinutes;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public LeaseRollupStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LeaseRollupStatus next) {
        switch (status) {
            case OPEN -> {
                return next == LeaseRollupStatus.IN_REVIEW || next == LeaseRollupStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == LeaseRollupStatus.RESOLVED || next == LeaseRollupStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LeaseRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedVolume() {
        return Math.round(exposure * minimum * 100.0) / 100.0;
    }

    public LeaseRollup copy() {
        return new LeaseRollup(code, name, quantity, exposure, durationMinutes, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
