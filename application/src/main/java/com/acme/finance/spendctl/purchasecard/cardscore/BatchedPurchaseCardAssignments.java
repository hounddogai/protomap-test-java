package com.acme.finance.spendctl.purchasecard.cardscore;

public final class BatchedPurchaseCardAssignments {
    private BatchedPurchaseCardAssignments() {}

    /** Starts a batched purchase card assignment in status created. */
    public static BatchedPurchaseCardAssignment newBatchedPurchaseCardAssignment(String code, String title) {
        return new BatchedPurchaseCardAssignment(
                code,
                title,
                0,
                0,
                "",
                "",
                0,
                0,
                BatchedPurchaseCardAssignmentStatus.CREATED);
    }
}
