package com.acme.finance.revrec.performanceobligation.manualobligationsegment;

public final class FallbackPerformanceObligationGroups {
    private FallbackPerformanceObligationGroups() {}

    /** Starts a fallback performance obligation group in status open. */
    public static FallbackPerformanceObligationGroup newFallbackPerformanceObligationGroup(String code, String title) {
        return new FallbackPerformanceObligationGroup(
                code,
                title,
                "",
                "",
                "",
                0,
                FallbackPerformanceObligationGroupStatus.OPEN);
    }
}
