package com.acme.finance.revrec.performanceobligation.allocation;

public final class BatchedPerformanceObligationExceptions {
    private BatchedPerformanceObligationExceptions() {}

    /** Starts a batched performance obligation exception in status proposed. */
    public static BatchedPerformanceObligationException newBatchedPerformanceObligationException(String code, String name) {
        return new BatchedPerformanceObligationException(
                code,
                name,
                0,
                0.0,
                0,
                0,
                0.0,
                BatchedPerformanceObligationExceptionStatus.PROPOSED);
    }
}
