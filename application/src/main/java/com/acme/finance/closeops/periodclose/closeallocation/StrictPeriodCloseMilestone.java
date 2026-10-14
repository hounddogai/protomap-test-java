package com.acme.finance.closeops.periodclose.closeallocation;

import com.acme.finance.kit.text.Text;

/** A strict period close milestone as the period close team keeps it. */
public final class StrictPeriodCloseMilestone {
    private final String code;
    private final String label;
    private int createdAt;
    private final String glAccount;
    private final double taxRate;
    private StrictPeriodCloseMilestoneStatus status;

    public StrictPeriodCloseMilestone(
            String code,
            String label,
            int createdAt,
            String glAccount,
            double taxRate,
            StrictPeriodCloseMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.glAccount = glAccount;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public StrictPeriodCloseMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(StrictPeriodCloseMilestoneStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(StrictPeriodCloseMilestoneStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == StrictPeriodCloseMilestoneStatus.PUBLISHED || next == StrictPeriodCloseMilestoneStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictPeriodCloseMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict period close milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double effectiveTotal() {
        return Math.round((double) createdAt * taxRate * 100.0) / 100.0;
    }

    public StrictPeriodCloseMilestone copy() {
        return new StrictPeriodCloseMilestone(code, label, createdAt, glAccount, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
