package com.acme.finance.cashmgmt.bankstatement.audit;

public final class BatchedBankStatementMetrics {
    private BatchedBankStatementMetrics() {}

    /** Starts a batched bank statement metric in status created. */
    public static BatchedBankStatementMetric newBatchedBankStatementMetric(String code, String name) {
        return new BatchedBankStatementMetric(code, name, "", false, "", 0.0, BatchedBankStatementMetricStatus.CREATED);
    }
}
