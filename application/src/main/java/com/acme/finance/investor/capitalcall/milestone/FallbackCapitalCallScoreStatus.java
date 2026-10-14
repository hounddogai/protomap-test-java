package com.acme.finance.investor.capitalcall.milestone;

/** Where a fallback capital call score is in its life cycle. */
public enum FallbackCapitalCallScoreStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    FallbackCapitalCallScoreStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
