package com.acme.finance.credit.rating.target;

import com.acme.finance.kit.text.Text;

/** A capped rating plan as the rating team keeps it. */
public final class CappedRatingPlan {
    private final String code;
    private final String label;
    private final String costCenter;
    private final int quantity;
    private final String contactEmail;
    private final double approvalLimit;
    private CappedRatingPlanStatus status;

    public CappedRatingPlan(
            String code,
            String label,
            String costCenter,
            int quantity,
            String contactEmail,
            double approvalLimit,
            CappedRatingPlanStatus status) {
        this.code = code;
        this.label = label;
        this.costCenter = costCenter;
        this.quantity = quantity;
        this.contactEmail = contactEmail;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public CappedRatingPlanStatus getStatus() {
        return status;
    }

    public void setStatus(CappedRatingPlanStatus status) {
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

    public boolean canMoveTo(CappedRatingPlanStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == CappedRatingPlanStatus.READY;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == CappedRatingPlanStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(CappedRatingPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped rating plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "capped rating plan", code);
    }

    public double adjustedTotal() {
        return Math.round((approvalLimit + (double) quantity) * 100.0) / 100.0;
    }

    public CappedRatingPlan copy() {
        return new CappedRatingPlan(code, label, costCenter, quantity, contactEmail, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
