package com.acme.finance.spendctl.purchasecard.claim;

public final class BatchedPurchaseCardAdjustments {
    private BatchedPurchaseCardAdjustments() {}

    /** Starts a batched purchase card adjustment in status new. */
    public static BatchedPurchaseCardAdjustment newBatchedPurchaseCardAdjustment(String code, String label) {
        return new BatchedPurchaseCardAdjustment(code, label, 0, 0.0, "", BatchedPurchaseCardAdjustmentStatus.NEW);
    }
}
