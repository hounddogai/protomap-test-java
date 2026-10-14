package com.acme.finance.spendctl.purchasecard.assignment;

public final class PurchaseCardAssignments {
    private PurchaseCardAssignments() {}

    /** Starts a purchase card assignment in status created. */
    public static PurchaseCardAssignment newPurchaseCardAssignment(String code, String title) {
        return new PurchaseCardAssignment(
                code,
                title,
                0,
                0,
                "",
                0,
                0.0,
                0,
                0,
                0.0,
                PurchaseCardAssignmentStatus.CREATED);
    }
}
