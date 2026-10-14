package com.acme.finance.revrec.performanceobligation.obligationsegment;

public final class PerformanceObligationAssignments {
    private PerformanceObligationAssignments() {}

    /** Starts a performance obligation assignment in status created. */
    public static PerformanceObligationAssignment newPerformanceObligationAssignment(String code, String name) {
        return new PerformanceObligationAssignment(
                code,
                name,
                0.0,
                0,
                "",
                "",
                0,
                0.0,
                0.0,
                "",
                0.0,
                PerformanceObligationAssignmentStatus.CREATED);
    }
}
