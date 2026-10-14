package com.acme.finance.revrec.performanceobligation.budget;

public final class FallbackPerformanceObligationExceptions {
    private FallbackPerformanceObligationExceptions() {}

    /** Starts a fallback performance obligation exception in status proposed. */
    public static FallbackPerformanceObligationException newFallbackPerformanceObligationException(String code, String name) {
        return new FallbackPerformanceObligationException(
                code,
                name,
                0,
                0.0,
                0.0,
                FallbackPerformanceObligationExceptionStatus.PROPOSED);
    }
}
