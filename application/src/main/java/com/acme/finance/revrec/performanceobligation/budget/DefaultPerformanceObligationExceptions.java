package com.acme.finance.revrec.performanceobligation.budget;

public final class DefaultPerformanceObligationExceptions {
    private DefaultPerformanceObligationExceptions() {}

    /** Starts a default performance obligation exception in status new. */
    public static DefaultPerformanceObligationException newDefaultPerformanceObligationException(String code, String title) {
        return new DefaultPerformanceObligationException(
                code,
                title,
                0.0,
                "",
                0,
                DefaultPerformanceObligationExceptionStatus.NEW);
    }
}
