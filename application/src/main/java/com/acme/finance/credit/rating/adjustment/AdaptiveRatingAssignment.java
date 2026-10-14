package com.acme.finance.credit.rating.adjustment;

import com.acme.finance.kit.text.Text;

/** The record of a adaptive rating assignment and its current status. */
public final class AdaptiveRatingAssignment {
    private final String code;
    private String label;
    private final boolean visible;
    private final boolean approved;
    private double interestRate;
    private int retries;
    private final double margin;
    private double floorValue;
    private final double weight;
    private AdaptiveRatingAssignmentStatus status;

    public AdaptiveRatingAssignment(
            String code,
            String label,
            boolean visible,
            boolean approved,
            double interestRate,
            int retries,
            double margin,
            double floorValue,
            double weight,
            AdaptiveRatingAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.visible = visible;
        this.approved = approved;
        this.interestRate = interestRate;
        this.retries = retries;
        this.margin = margin;
        this.floorValue = floorValue;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isVisible() {
        return visible;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public double getMargin() {
        return margin;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public double getWeight() {
        return weight;
    }

    public AdaptiveRatingAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveRatingAssignmentStatus status) {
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

    public boolean canMoveTo(AdaptiveRatingAssignmentStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == AdaptiveRatingAssignmentStatus.CANCELLED;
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

    public void moveTo(AdaptiveRatingAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive rating assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedLoad() {
        return Math.round(((double) retries - weight) * 100.0) / 100.0;
    }

    public AdaptiveRatingAssignment copy() {
        return new AdaptiveRatingAssignment(
                code,
                label,
                visible,
                approved,
                interestRate,
                retries,
                margin,
                floorValue,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
