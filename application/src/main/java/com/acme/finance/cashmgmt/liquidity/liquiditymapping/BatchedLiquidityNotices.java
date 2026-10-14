package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

public final class BatchedLiquidityNotices {
    private BatchedLiquidityNotices() {}

    /** Starts a batched liquidity notice in status proposed. */
    public static BatchedLiquidityNotice newBatchedLiquidityNotice(String code, String label) {
        return new BatchedLiquidityNotice(code, label, false, "", 0.0, BatchedLiquidityNoticeStatus.PROPOSED);
    }
}
