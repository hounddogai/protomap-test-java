package com.acme.finance.spendctl.purchasecard.review;

public final class PurchaseCardAllocations {
    private PurchaseCardAllocations() {}

    /** Starts a purchase card allocation in status proposed. */
    public static PurchaseCardAllocation newPurchaseCardAllocation(String code, String label) {
        return new PurchaseCardAllocation(code, label, 0, 0.0, 0.0, PurchaseCardAllocationStatus.PROPOSED);
    }
}
