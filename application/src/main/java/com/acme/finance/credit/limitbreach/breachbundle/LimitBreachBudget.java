package com.acme.finance.credit.limitbreach.breachbundle;

import com.acme.finance.kit.text.Text;

/** A limit breach budget. Its code is unique within a tenant. */
public final class LimitBreachBudget {
    private final String code;
    private final String label;
    private String name;
    private int expiresAt;
    private final boolean active;
    private final double approvalLimit;
    private final int graceDays;
    private double score;
    private final int batchSize;
    private final int retries;
    private LimitBreachBudgetStatus status;

    public LimitBreachBudget(
            String code,
            String label,
            String name,
            int expiresAt,
            boolean active,
            double approvalLimit,
            int graceDays,
            double score,
            int batchSize,
            int retries,
            LimitBreachBudgetStatus status) {
        this.code = code;
        this.label = label;
        this.name = name;
        this.expiresAt = expiresAt;
        this.active = active;
        this.approvalLimit = approvalLimit;
        this.graceDays = graceDays;
        this.score = score;
        this.batchSize = batchSize;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public boolean isActive() {
        return active;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getRetries() {
        return retries;
    }

    public LimitBreachBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachBudgetStatus status) {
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

    public boolean canMoveTo(LimitBreachBudgetStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == LimitBreachBudgetStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == LimitBreachBudgetStatus.CANCELLED;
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

    public void moveTo(LimitBreachBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double projectedVolume() {
        return Math.round(((double) batchSize + approvalLimit) * 100.0) / 100.0;
    }

    public LimitBreachBudget copy() {
        return new LimitBreachBudget(
                code,
                label,
                name,
                expiresAt,
                active,
                approvalLimit,
                graceDays,
                score,
                batchSize,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
