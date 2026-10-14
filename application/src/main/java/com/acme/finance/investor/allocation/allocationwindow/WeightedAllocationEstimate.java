package com.acme.finance.investor.allocation.allocationwindow;

import com.acme.finance.kit.text.Text;

/** A weighted allocation estimate. Its code is unique within a tenant. */
public final class WeightedAllocationEstimate {
    private final String code;
    private final String label;
    private final double rate;
    private final double maximum;
    private final boolean active;
    private final String entityCode;
    private WeightedAllocationEstimateStatus status;

    public WeightedAllocationEstimate(
            String code,
            String label,
            double rate,
            double maximum,
            boolean active,
            String entityCode,
            WeightedAllocationEstimateStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.maximum = maximum;
        this.active = active;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getRate() {
        return rate;
    }

    public double getMaximum() {
        return maximum;
    }

    public boolean isActive() {
        return active;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public WeightedAllocationEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedAllocationEstimateStatus status) {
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

    public boolean canMoveTo(WeightedAllocationEstimateStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == WeightedAllocationEstimateStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(WeightedAllocationEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted allocation estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedExposure() {
        return Math.round((rate + maximum) * 100.0) / 100.0;
    }

    public WeightedAllocationEstimate copy() {
        return new WeightedAllocationEstimate(code, label, rate, maximum, active, entityCode, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
