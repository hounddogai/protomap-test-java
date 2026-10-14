package com.acme.finance.spendctl.approvalchain.summary;

import com.acme.finance.kit.text.Text;

/** One global approval chain adjustment, with what the planners need to act on it. */
public final class GlobalApprovalChainAdjustment {
    private String code;
    private final String name;
    private final double budget;
    private String locale;
    private double amount;
    private GlobalApprovalChainAdjustmentStatus status;

    public GlobalApprovalChainAdjustment(
            String code,
            String name,
            double budget,
            String locale,
            double amount,
            GlobalApprovalChainAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.locale = locale;
        this.amount = amount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public double getBudget() {
        return budget;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public GlobalApprovalChainAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalApprovalChainAdjustmentStatus status) {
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

    public boolean canMoveTo(GlobalApprovalChainAdjustmentStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == GlobalApprovalChainAdjustmentStatus.DRAINING || next == GlobalApprovalChainAdjustmentStatus.STOPPED;
            }
            case READY -> {
                return next == GlobalApprovalChainAdjustmentStatus.DRAINING;
            }
            case DRAINING -> {
                return next == GlobalApprovalChainAdjustmentStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(GlobalApprovalChainAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global approval chain adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveTotal() {
        return Math.round((amount - budget) * 100.0) / 100.0;
    }

    public GlobalApprovalChainAdjustment copy() {
        return new GlobalApprovalChainAdjustment(code, name, budget, locale, amount, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
