package com.acme.finance.spendctl.approvalchain.estimate;

import com.acme.finance.kit.text.Text;

/** One approval chain digest, with what the planners need to act on it. */
public final class ApprovalChainDigest {
    private String code;
    private String label;
    private int updatedAt;
    private double budget;
    private final String category;
    private ApprovalChainDigestStatus status;

    public ApprovalChainDigest(
            String code,
            String label,
            int updatedAt,
            double budget,
            String category,
            ApprovalChainDigestStatus status) {
        this.code = code;
        this.label = label;
        this.updatedAt = updatedAt;
        this.budget = budget;
        this.category = category;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public String getCategory() {
        return category;
    }

    public ApprovalChainDigestStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainDigestStatus status) {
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

    public boolean canMoveTo(ApprovalChainDigestStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == ApprovalChainDigestStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "approval chain digest", code);
    }

    public double effectiveTotal() {
        return Math.round((double) updatedAt * budget * 100.0) / 100.0;
    }

    public ApprovalChainDigest copy() {
        return new ApprovalChainDigest(code, label, updatedAt, budget, category, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
