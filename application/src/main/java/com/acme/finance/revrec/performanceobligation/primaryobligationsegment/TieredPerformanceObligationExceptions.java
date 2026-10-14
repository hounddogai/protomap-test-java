package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

public final class TieredPerformanceObligationExceptions {
    private TieredPerformanceObligationExceptions() {}

    /** Starts a tiered performance obligation exception in status draft. */
    public static TieredPerformanceObligationException newTieredPerformanceObligationException(String code, String name) {
        return new TieredPerformanceObligationException(
                code,
                name,
                0,
                "",
                false,
                "",
                0.0,
                0,
                0.0,
                TieredPerformanceObligationExceptionStatus.DRAFT);
    }
}
