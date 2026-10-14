package com.acme.finance.spendctl.spendlimit.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a spend limit allocation and its current status. */
public final class SpendLimitAllocation {
    private final String code;
    private final String name;
    private final boolean pinned;
    private final int retries;
    private final int limit;
    private final int priority;
    private SpendLimitAllocationStatus status;

    public SpendLimitAllocation(
            String code,
            String name,
            boolean pinned,
            int retries,
            int limit,
            int priority,
            SpendLimitAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.pinned = pinned;
        this.retries = retries;
        this.limit = limit;
        this.priority = priority;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getRetries() {
        return retries;
    }

    public int getLimit() {
        return limit;
    }

    public int getPriority() {
        return priority;
    }

    public SpendLimitAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitAllocationStatus status) {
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

    public boolean canMoveTo(SpendLimitAllocationStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == SpendLimitAllocationStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "spend limit allocation", code);
    }

    public double projectedValue() {
        return Math.round(((double) priority + (double) limit) * 100.0) / 100.0;
    }

    public SpendLimitAllocation copy() {
        return new SpendLimitAllocation(code, name, pinned, retries, limit, priority, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
