package com.acme.finance.investor.fund.assignment;

public final class BatchedFundMetrics {
    private BatchedFundMetrics() {}

    /** Starts a batched fund metric in status open. */
    public static BatchedFundMetric newBatchedFundMetric(String code, String name) {
        return new BatchedFundMetric(code, name, "", 0.0, 0.0, 0, "", "", BatchedFundMetricStatus.OPEN);
    }
}
