package com.acme.finance.spendctl.purchasecard.review;

import com.acme.finance.kit.text.Text;

/** One purchase card allocation, with what the planners need to act on it. */
public final class PurchaseCardAllocation {
    private String code;
    private String label;
    private int attempts;
    private double interestRate;
    private double budget;
    private PurchaseCardAllocationStatus status;

    public PurchaseCardAllocation(
            String code,
            String label,
            int attempts,
            double interestRate,
            double budget,
            PurchaseCardAllocationStatus status) {
        this.code = code;
        this.label = label;
        this.attempts = attempts;
        this.interestRate = interestRate;
        this.budget = budget;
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

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public PurchaseCardAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardAllocationStatus status) {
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

    public boolean canMoveTo(PurchaseCardAllocationStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(PurchaseCardAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netExposure() {
        return Math.round(interestRate * (double) attempts * 100.0) / 100.0;
    }

    public PurchaseCardAllocation copy() {
        return new PurchaseCardAllocation(code, label, attempts, interestRate, budget, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
