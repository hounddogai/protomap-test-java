package com.acme.finance.revrec.performanceobligation.milestone;

/** Where a lenient performance obligation agreement is in its life cycle. */
public enum LenientPerformanceObligationAgreementStatus {
    PLANNED("planned"),
    SCHEDULED("scheduled"),
    IN_PROGRESS("in_progress"),
    COMPLETED("completed"),
    CANCELLED("cancelled");

    private final String wire;

    LenientPerformanceObligationAgreementStatus(String wire) {
        this.wire = wire;
    }

    @Override
    public String toString() {
        return wire;
    }
}
