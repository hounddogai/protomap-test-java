package com.acme.finance.revrec.performanceobligation.exception;

public final class GlobalPerformanceObligationExceptions {
    private GlobalPerformanceObligationExceptions() {}

    /** Starts a global performance obligation exception in status new. */
    public static GlobalPerformanceObligationException newGlobalPerformanceObligationException(String code, String name) {
        return new GlobalPerformanceObligationException(
                code,
                name,
                0,
                false,
                "",
                0,
                0.0,
                0.0,
                "",
                GlobalPerformanceObligationExceptionStatus.NEW);
    }
}
