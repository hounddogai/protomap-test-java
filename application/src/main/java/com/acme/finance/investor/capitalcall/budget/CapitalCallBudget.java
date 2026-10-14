package com.acme.finance.investor.capitalcall.budget;

import com.acme.finance.kit.text.Text;

/** A capital call budget. Its code is unique within a tenant. */
public final class CapitalCallBudget {
    private final String code;
    private final String name;
    private final String fiscalPeriod;
    private final double cost;
    private final int bookingDate;
    private final String source;
    private CapitalCallBudgetStatus status;

    public CapitalCallBudget(
            String code,
            String name,
            String fiscalPeriod,
            double cost,
            int bookingDate,
            String source,
            CapitalCallBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.fiscalPeriod = fiscalPeriod;
        this.cost = cost;
        this.bookingDate = bookingDate;
        this.source = source;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getCost() {
        return cost;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getSource() {
        return source;
    }

    public CapitalCallBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallBudgetStatus status) {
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

    public boolean canMoveTo(CapitalCallBudgetStatus next) {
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
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == CapitalCallBudgetStatus.REOPENED || next == CapitalCallBudgetStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == CapitalCallBudgetStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netTotal() {
        return Math.round((cost - (double) bookingDate) * 100.0) / 100.0;
    }

    public CapitalCallBudget copy() {
        return new CapitalCallBudget(code, name, fiscalPeriod, cost, bookingDate, source, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
