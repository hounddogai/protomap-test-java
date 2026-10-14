package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.text.Text;

/** The record of a capped spend limit milestone and its current status. */
public final class CappedSpendLimitMilestone {
    private final String code;
    private final String label;
    private final int capacity;
    private final String category;
    private final int graceDays;
    private final double amount;
    private final String title;
    private CappedSpendLimitMilestoneStatus status;

    public CappedSpendLimitMilestone(
            String code,
            String label,
            int capacity,
            String category,
            int graceDays,
            double amount,
            String title,
            CappedSpendLimitMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.capacity = capacity;
        this.category = category;
        this.graceDays = graceDays;
        this.amount = amount;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getCategory() {
        return category;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getAmount() {
        return amount;
    }

    public String getTitle() {
        return title;
    }

    public CappedSpendLimitMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(CappedSpendLimitMilestoneStatus status) {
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

    public boolean canMoveTo(CappedSpendLimitMilestoneStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CappedSpendLimitMilestoneStatus.IN_REVIEW || next == CappedSpendLimitMilestoneStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == CappedSpendLimitMilestoneStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CappedSpendLimitMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped spend limit milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "capped spend limit milestone", code);
    }

    public double projectedValue() {
        return Math.round(amount * (double) graceDays * 100.0) / 100.0;
    }

    public CappedSpendLimitMilestone copy() {
        return new CappedSpendLimitMilestone(code, label, capacity, category, graceDays, amount, title, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
