package com.acme.finance.revrec.performanceobligation.entry;

public final class PerformanceObligationGroups {
    private PerformanceObligationGroups() {}

    /** Starts a performance obligation group in status requested. */
    public static PerformanceObligationGroup newPerformanceObligationGroup(String code, String name) {
        return new PerformanceObligationGroup(
                code,
                name,
                "",
                0,
                "",
                0,
                0.0,
                0,
                0,
                PerformanceObligationGroupStatus.REQUESTED);
    }
}
