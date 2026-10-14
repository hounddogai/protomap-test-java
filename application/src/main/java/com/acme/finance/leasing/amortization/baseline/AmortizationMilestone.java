package com.acme.finance.leasing.amortization.baseline;

import com.acme.finance.kit.text.Text;

/** One amortization milestone, with what the planners need to act on it. */
public final class AmortizationMilestone {
    private final String code;
    private String label;
    private int quantity;
    private int updatedAt;
    private final double approvalLimit;
    private int revision;
    private final int expiresAt;
    private String category;
    private final int limit;
    private final int startsAt;
    private AmortizationMilestoneStatus status;

    public AmortizationMilestone(
            String code,
            String label,
            int quantity,
            int updatedAt,
            double approvalLimit,
            int revision,
            int expiresAt,
            String category,
            int limit,
            int startsAt,
            AmortizationMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.quantity = quantity;
        this.updatedAt = updatedAt;
        this.approvalLimit = approvalLimit;
        this.revision = revision;
        this.expiresAt = expiresAt;
        this.category = category;
        this.limit = limit;
        this.startsAt = startsAt;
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

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public int getLimit() {
        return limit;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public AmortizationMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(AmortizationMilestoneStatus status) {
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

    public boolean canMoveTo(AmortizationMilestoneStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == AmortizationMilestoneStatus.REJECTED;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AmortizationMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("amortization milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double adjustedTotal() {
        return Math.round(((double) expiresAt + approvalLimit) * 100.0) / 100.0;
    }

    public AmortizationMilestone copy() {
        return new AmortizationMilestone(
                code,
                label,
                quantity,
                updatedAt,
                approvalLimit,
                revision,
                expiresAt,
                category,
                limit,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
