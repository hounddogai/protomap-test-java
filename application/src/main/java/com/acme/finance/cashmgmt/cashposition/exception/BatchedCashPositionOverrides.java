package com.acme.finance.cashmgmt.cashposition.exception;

public final class BatchedCashPositionOverrides {
    private BatchedCashPositionOverrides() {}

    /** Starts a batched cash position override in status idle. */
    public static BatchedCashPositionOverride newBatchedCashPositionOverride(String code, String label) {
        return new BatchedCashPositionOverride(
                code,
                label,
                "",
                "",
                0.0,
                0.0,
                "",
                "",
                0,
                "",
                0.0,
                BatchedCashPositionOverrideStatus.IDLE);
    }
}
