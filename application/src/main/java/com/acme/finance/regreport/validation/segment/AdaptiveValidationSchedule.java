package com.acme.finance.regreport.validation.segment;

import com.acme.finance.kit.text.Text;

/** A adaptive validation schedule. Its code is unique within a tenant. */
public final class AdaptiveValidationSchedule {
    private String code;
    private final String label;
    private String summary;
    private final String ownerId;
    private final int capacity;
    private final double minimum;
    private final double ceiling;
    private double floorValue;
    private final double interestRate;
    private AdaptiveValidationScheduleStatus status;

    public AdaptiveValidationSchedule(
            String code,
            String label,
            String summary,
            String ownerId,
            int capacity,
            double minimum,
            double ceiling,
            double floorValue,
            double interestRate,
            AdaptiveValidationScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.summary = summary;
        this.ownerId = ownerId;
        this.capacity = capacity;
        this.minimum = minimum;
        this.ceiling = ceiling;
        this.floorValue = floorValue;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public AdaptiveValidationScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveValidationScheduleStatus status) {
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

    public boolean canMoveTo(AdaptiveValidationScheduleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == AdaptiveValidationScheduleStatus.SCHEDULED || next == AdaptiveValidationScheduleStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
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
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveValidationScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive validation schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedTotal() {
        return Math.round(((double) capacity + floorValue) * 100.0) / 100.0;
    }

    public AdaptiveValidationSchedule copy() {
        return new AdaptiveValidationSchedule(
                code,
                label,
                summary,
                ownerId,
                capacity,
                minimum,
                ceiling,
                floorValue,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
