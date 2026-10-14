package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.text.Text;

/** A policy breach baseline as the policy breach team keeps it. */
public final class PolicyBreachBaseline {
    private final String code;
    private final String name;
    private final boolean active;
    private final double ratio;
    private int updatedAt;
    private final String ownerId;
    private final double approvalLimit;
    private final double budget;
    private final int batchSize;
    private final String category;
    private PolicyBreachBaselineStatus status;

    public PolicyBreachBaseline(
            String code,
            String name,
            boolean active,
            double ratio,
            int updatedAt,
            String ownerId,
            double approvalLimit,
            double budget,
            int batchSize,
            String category,
            PolicyBreachBaselineStatus status) {
        this.code = code;
        this.name = name;
        this.active = active;
        this.ratio = ratio;
        this.updatedAt = updatedAt;
        this.ownerId = ownerId;
        this.approvalLimit = approvalLimit;
        this.budget = budget;
        this.batchSize = batchSize;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isActive() {
        return active;
    }

    public double getRatio() {
        return ratio;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getBudget() {
        return budget;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getCategory() {
        return category;
    }

    public PolicyBreachBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachBaselineStatus status) {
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

    public boolean canMoveTo(PolicyBreachBaselineStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PolicyBreachBaselineStatus.IN_REVIEW || next == PolicyBreachBaselineStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == PolicyBreachBaselineStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double netExposure() {
        return Math.round(((double) batchSize + budget) * 100.0) / 100.0;
    }

    public PolicyBreachBaseline copy() {
        return new PolicyBreachBaseline(
                code,
                name,
                active,
                ratio,
                updatedAt,
                ownerId,
                approvalLimit,
                budget,
                batchSize,
                category,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
