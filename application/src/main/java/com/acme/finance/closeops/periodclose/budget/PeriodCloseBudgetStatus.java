package com.acme.finance.closeops.periodclose.budget;

/** Where a period close budget is in its life cycle. */
public enum PeriodCloseBudgetStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    PeriodCloseBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
