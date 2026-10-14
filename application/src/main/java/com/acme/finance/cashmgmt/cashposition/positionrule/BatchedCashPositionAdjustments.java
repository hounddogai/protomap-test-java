package com.acme.finance.cashmgmt.cashposition.positionrule;

public final class BatchedCashPositionAdjustments {
    private BatchedCashPositionAdjustments() {}

    /** Starts a batched cash position adjustment in status proposed. */
    public static BatchedCashPositionAdjustment newBatchedCashPositionAdjustment(String code, String label) {
        return new BatchedCashPositionAdjustment(
                code,
                label,
                "",
                0.0,
                false,
                "",
                0,
                "",
                0,
                "",
                BatchedCashPositionAdjustmentStatus.PROPOSED);
    }
}
