package com.acme.finance.spendctl.spendlimit.budget;

import com.acme.finance.kit.text.Text;

/** A spend limit budget. Its code is unique within a tenant. */
public final class SpendLimitBudget {
    private final String code;
    private final String name;
    private final double fxRate;
    private final int batchSize;
    private final int quantity;
    private final double approvalLimit;
    private SpendLimitBudgetStatus status;

    public SpendLimitBudget(
            String code,
            String name,
            double fxRate,
            int batchSize,
            int quantity,
            double approvalLimit,
            SpendLimitBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.batchSize = batchSize;
        this.quantity = quantity;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public SpendLimitBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitBudgetStatus status) {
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

    public boolean canMoveTo(SpendLimitBudgetStatus next) {
        switch (status) {
            case IDLE -> {
                return next == SpendLimitBudgetStatus.DRAINING;
            }
            case WARMING -> {
                return next == SpendLimitBudgetStatus.DRAINING;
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
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "spend limit budget", code);
    }

    public double netVolume() {
        return Math.round((fxRate + approvalLimit) * 100.0) / 100.0;
    }

    public SpendLimitBudget copy() {
        return new SpendLimitBudget(code, name, fxRate, batchSize, quantity, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
