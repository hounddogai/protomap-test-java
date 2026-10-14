package com.acme.finance.revrec.performanceobligation.obligationentry;

public final class PerformanceObligationExceptions {
    private PerformanceObligationExceptions() {}

    /** Starts a performance obligation exception in status created. */
    public static PerformanceObligationException newPerformanceObligationException(String code, String label) {
        return new PerformanceObligationException(
                code,
                label,
                0.0,
                "",
                0,
                "",
                "",
                0,
                0,
                "",
                PerformanceObligationExceptionStatus.CREATED);
    }
}
