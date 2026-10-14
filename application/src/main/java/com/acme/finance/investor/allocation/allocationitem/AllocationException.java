package com.acme.finance.investor.allocation.allocationitem;

import com.acme.finance.kit.text.Text;

/** One allocation exception, with what the planners need to act on it. */
public final class AllocationException {
    private final String code;
    private final String name;
    private final double budget;
    private int createdAt;
    private final int priority;
    private final String country;
    private AllocationExceptionStatus status;

    public AllocationException(
            String code,
            String name,
            double budget,
            int createdAt,
            int priority,
            String country,
            AllocationExceptionStatus status) {
        this.code = code;
        this.name = name;
        this.budget = budget;
        this.createdAt = createdAt;
        this.priority = priority;
        this.country = country;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getPriority() {
        return priority;
    }

    public String getCountry() {
        return country;
    }

    public AllocationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationExceptionStatus status) {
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

    public boolean canMoveTo(AllocationExceptionStatus next) {
        switch (status) {
            case OPEN -> {
                return next == AllocationExceptionStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                return next == AllocationExceptionStatus.RESOLVED || next == AllocationExceptionStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == AllocationExceptionStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == AllocationExceptionStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(AllocationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedLoad() {
        return Math.round(budget * (double) createdAt * 100.0) / 100.0;
    }

    public AllocationException copy() {
        return new AllocationException(code, name, budget, createdAt, priority, country, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
