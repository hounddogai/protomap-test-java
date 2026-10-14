package com.acme.finance.investor.commitment.milestone;

import com.acme.finance.kit.text.Text;

/** The record of a commitment milestone and its current status. */
public final class CommitmentMilestone {
    private final String code;
    private final String name;
    private final String category;
    private final double principal;
    private final double amount;
    private final String unit;
    private CommitmentMilestoneStatus status;

    public CommitmentMilestone(
            String code,
            String name,
            String category,
            double principal,
            double amount,
            String unit,
            CommitmentMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.category = category;
        this.principal = principal;
        this.amount = amount;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getAmount() {
        return amount;
    }

    public String getUnit() {
        return unit;
    }

    public CommitmentMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentMilestoneStatus status) {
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

    public boolean canMoveTo(CommitmentMilestoneStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == CommitmentMilestoneStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CommitmentMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveLoad() {
        return Math.round((amount - principal) * 100.0) / 100.0;
    }

    public CommitmentMilestone copy() {
        return new CommitmentMilestone(code, name, category, principal, amount, unit, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
