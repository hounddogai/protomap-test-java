package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.kit.text.Text;

/** A approval chain budget as the approval chain team keeps it. */
public final class ApprovalChainBudget {
    private String code;
    private String title;
    private double discount;
    private final double cost;
    private final double interestRate;
    private final int batchSize;
    private final boolean active;
    private final int attempts;
    private ApprovalChainBudgetStatus status;

    public ApprovalChainBudget(
            String code,
            String title,
            double discount,
            double cost,
            double interestRate,
            int batchSize,
            boolean active,
            int attempts,
            ApprovalChainBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.discount = discount;
        this.cost = cost;
        this.interestRate = interestRate;
        this.batchSize = batchSize;
        this.active = active;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public double getCost() {
        return cost;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public boolean isActive() {
        return active;
    }

    public int getAttempts() {
        return attempts;
    }

    public ApprovalChainBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainBudgetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ApprovalChainBudgetStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "approval chain budget", code);
    }

    public double netValue() {
        return Math.round(((double) attempts + cost) * 100.0) / 100.0;
    }

    public ApprovalChainBudget copy() {
        return new ApprovalChainBudget(code, title, discount, cost, interestRate, batchSize, active, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
