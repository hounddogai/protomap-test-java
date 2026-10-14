package com.acme.finance.investor.capitalcall.agreement;

import com.acme.finance.kit.text.Text;

/** A capital call window as the capital call team keeps it. */
public final class CapitalCallWindow {
    private final String code;
    private final String name;
    private int endsAt;
    private final double amount;
    private final double budget;
    private final int limit;
    private CapitalCallWindowStatus status;

    public CapitalCallWindow(
            String code,
            String name,
            int endsAt,
            double amount,
            double budget,
            int limit,
            CapitalCallWindowStatus status) {
        this.code = code;
        this.name = name;
        this.endsAt = endsAt;
        this.amount = amount;
        this.budget = budget;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getAmount() {
        return amount;
    }

    public double getBudget() {
        return budget;
    }

    public int getLimit() {
        return limit;
    }

    public CapitalCallWindowStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallWindowStatus status) {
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

    public boolean canMoveTo(CapitalCallWindowStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == CapitalCallWindowStatus.SUSPENDED || next == CapitalCallWindowStatus.CLOSED;
            }
            case PENDING -> {
                return next == CapitalCallWindowStatus.ACTIVE || next == CapitalCallWindowStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedExposure() {
        return Math.round((budget + amount) * 100.0) / 100.0;
    }

    public CapitalCallWindow copy() {
        return new CapitalCallWindow(code, name, endsAt, amount, budget, limit, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
