package com.acme.finance.spendctl.purchasecard.tier;

public final class PurchaseCardCycles {
    private PurchaseCardCycles() {}

    /** Starts a purchase card cycle in status proposed. */
    public static PurchaseCardCycle newPurchaseCardCycle(String code, String name) {
        return new PurchaseCardCycle(code, name, 0, 0, "", "", "", "", 0.0, 0.0, PurchaseCardCycleStatus.PROPOSED);
    }
}
