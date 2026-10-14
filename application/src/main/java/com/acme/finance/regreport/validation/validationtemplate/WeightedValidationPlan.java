package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.text.Text;

/** The record of a weighted validation plan and its current status. */
public final class WeightedValidationPlan {
    private final String code;
    private final String label;
    private final double approvalLimit;
    private final int quantity;
    private final double floorValue;
    private WeightedValidationPlanStatus status;

    public WeightedValidationPlan(
            String code,
            String label,
            double approvalLimit,
            int quantity,
            double floorValue,
            WeightedValidationPlanStatus status) {
        this.code = code;
        this.label = label;
        this.approvalLimit = approvalLimit;
        this.quantity = quantity;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public WeightedValidationPlanStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedValidationPlanStatus status) {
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

    public boolean canMoveTo(WeightedValidationPlanStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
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
                return next == WeightedValidationPlanStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(WeightedValidationPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted validation plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveExposure() {
        return Math.round((approvalLimit + (double) quantity) * 100.0) / 100.0;
    }

    public WeightedValidationPlan copy() {
        return new WeightedValidationPlan(code, label, approvalLimit, quantity, floorValue, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
