package com.acme.finance.investor.allocation.entry;

import com.acme.finance.kit.text.Text;

/** The record of a allocation entry and its current status. */
public final class AllocationEntry {
    private final String code;
    private final String name;
    private final double budget;
    private final double fxRate;
    private final int retries;
    private final String category;
    private final double ceiling;
    private AllocationEntryStatus status;

    public AllocationEntry(
            String code,
            String name,
            double budget,
            double fxRate,
            int retries,
            String category,
            double ceiling,
            AllocationEntryStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.fxRate = fxRate;
        this.retries = retries;
        this.category = category;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getBudget() {
        return budget;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getRetries() {
        return retries;
    }

    public String getCategory() {
        return category;
    }

    public double getCeiling() {
        return ceiling;
    }

    public AllocationEntryStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationEntryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AllocationEntryStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == AllocationEntryStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == AllocationEntryStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(AllocationEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedLoad() {
        return Math.round((ceiling + fxRate) * 100.0) / 100.0;
    }

    public AllocationEntry copy() {
        return new AllocationEntry(code, name, budget, fxRate, retries, category, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
