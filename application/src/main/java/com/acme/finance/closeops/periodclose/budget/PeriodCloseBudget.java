package com.acme.finance.closeops.periodclose.budget;

import com.acme.finance.kit.text.Text;

/** A period close budget. Its code is unique within a tenant. */
public final class PeriodCloseBudget {
    private final String code;
    private final String name;
    private final String fiscalPeriod;
    private final String currency;
    private final String segment;
    private final int capacity;
    private PeriodCloseBudgetStatus status;

    public PeriodCloseBudget(
            String code,
            String name,
            String fiscalPeriod,
            String currency,
            String segment,
            int capacity,
            PeriodCloseBudgetStatus status) {
        this.code = code;
        this.name = name;
        this.fiscalPeriod = fiscalPeriod;
        this.currency = currency;
        this.segment = segment;
        this.capacity = capacity;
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

    public String getCurrency() {
        return currency;
    }

    public String getSegment() {
        return segment;
    }

    public int getCapacity() {
        return capacity;
    }

    public PeriodCloseBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(PeriodCloseBudgetStatus status) {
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

    public boolean canMoveTo(PeriodCloseBudgetStatus next) {
        switch (status) {
            case OPEN -> {
                return next == PeriodCloseBudgetStatus.IN_REVIEW;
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
                return next == PeriodCloseBudgetStatus.REOPENED;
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

    public void moveTo(PeriodCloseBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("period close budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double measuredValue() {
        return (double) capacity;
    }

    public PeriodCloseBudget copy() {
        return new PeriodCloseBudget(code, name, fiscalPeriod, currency, segment, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
