package com.acme.finance.revrec.performanceobligation.obligationcycle;

public final class FallbackPerformanceObligationCycles {
    private FallbackPerformanceObligationCycles() {}

    /** Starts a fallback performance obligation cycle in status draft. */
    public static FallbackPerformanceObligationCycle newFallbackPerformanceObligationCycle(String code, String title) {
        return new FallbackPerformanceObligationCycle(
                code,
                title,
                0,
                0.0,
                0.0,
                FallbackPerformanceObligationCycleStatus.DRAFT);
    }
}
