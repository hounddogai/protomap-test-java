package com.acme.finance.revrec.billing.budget;

import com.acme.finance.kit.text.Text;

/** The record of a billing budget and its current status. */
public final class BillingBudget {
    private String code;
    private String title;
    private final boolean archived;
    private final boolean active;
    private final int durationMinutes;
    private final boolean pinned;
    private BillingBudgetStatus status;

    public BillingBudget(
            String code,
            String title,
            boolean archived,
            boolean active,
            int durationMinutes,
            boolean pinned,
            BillingBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.active = active;
        this.durationMinutes = durationMinutes;
        this.pinned = pinned;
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

    public boolean isArchived() {
        return archived;
    }

    public boolean isActive() {
        return active;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isPinned() {
        return pinned;
    }

    public BillingBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(BillingBudgetStatus status) {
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

    public boolean canMoveTo(BillingBudgetStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == BillingBudgetStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == BillingBudgetStatus.REVOKED || next == BillingBudgetStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == BillingBudgetStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(BillingBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("billing budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double measuredValue() {
        return (double) durationMinutes;
    }

    public BillingBudget copy() {
        return new BillingBudget(code, title, archived, active, durationMinutes, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
