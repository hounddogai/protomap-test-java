package com.acme.finance.cashmgmt.cashposition.template;

import com.acme.finance.kit.text.Text;

/** A cash position budget. Its code is unique within a tenant. */
public final class CashPositionBudget {
    private final String code;
    private final String name;
    private final String notes;
    private final boolean pinned;
    private final int attempts;
    private final int limit;
    private final double approvalLimit;
    private CashPositionBudgetStatus status;

    public CashPositionBudget(
            String code,
            String name,
            String notes,
            boolean pinned,
            int attempts,
            int limit,
            double approvalLimit,
            CashPositionBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.notes = notes;
        this.pinned = pinned;
        this.attempts = attempts;
        this.limit = limit;
        this.approvalLimit = approvalLimit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getNotes() {
        return notes;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getLimit() {
        return limit;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public CashPositionBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionBudgetStatus status) {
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

    public boolean canMoveTo(CashPositionBudgetStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == CashPositionBudgetStatus.REVOKED || next == CashPositionBudgetStatus.EXPIRED;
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

    public void moveTo(CashPositionBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "cash position budget", code);
    }

    public double effectiveValue() {
        return Math.round((double) attempts * approvalLimit * 100.0) / 100.0;
    }

    public CashPositionBudget copy() {
        return new CashPositionBudget(code, name, notes, pinned, attempts, limit, approvalLimit, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
