package com.acme.finance.cashmgmt.pool.threshold;

public final class BatchedPoolThresholds {
    private BatchedPoolThresholds() {}

    /** Starts a batched pool threshold in status proposed. */
    public static BatchedPoolThreshold newBatchedPoolThreshold(String code, String name) {
        return new BatchedPoolThreshold(
                code,
                name,
                "",
                "",
                "",
                "",
                0.0,
                0,
                0.0,
                0,
                "",
                BatchedPoolThresholdStatus.PROPOSED);
    }
}
