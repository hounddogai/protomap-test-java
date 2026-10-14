package com.acme.finance.revrec.performanceobligation.budget;

/** Where a rolling performance obligation budget is in its life cycle. */
public enum RollingPerformanceObligationBudgetStatus {
    OPEN("open"),
    IN_REVIEW("in_review"),
    RESOLVED("resolved"),
    REOPENED("reopened"),
    ARCHIVED("archived");

    private final String wire;

    RollingPerformanceObligationBudgetStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
