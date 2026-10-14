package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.text.Text;

/** The record of a plan version baseline and its current status. */
public final class PlanVersionBaseline {
    private String code;
    private final String label;
    private final String entityCode;
    private final double minimum;
    private double weight;
    private final String ownerId;
    private double approvalLimit;
    private PlanVersionBaselineStatus status;

    public PlanVersionBaseline(
            String code,
            String label,
            String entityCode,
            double minimum,
            double weight,
            String ownerId,
            double approvalLimit,
            PlanVersionBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.minimum = minimum;
        this.weight = weight;
        this.ownerId = ownerId;
        this.approvalLimit = approvalLimit;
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

    public String getEntityCode() {
        return entityCode;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public PlanVersionBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(PlanVersionBaselineStatus status) {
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

    public boolean canMoveTo(PlanVersionBaselineStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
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
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PlanVersionBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("plan version baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double adjustedValue() {
        return Math.round((approvalLimit - minimum) * 100.0) / 100.0;
    }

    public PlanVersionBaseline copy() {
        return new PlanVersionBaseline(code, label, entityCode, minimum, weight, ownerId, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
