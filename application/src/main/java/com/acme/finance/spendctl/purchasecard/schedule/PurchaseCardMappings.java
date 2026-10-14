package com.acme.finance.spendctl.purchasecard.schedule;

public final class PurchaseCardMappings {
    private PurchaseCardMappings() {}

    /** Starts a purchase card mapping in status open. */
    public static PurchaseCardMapping newPurchaseCardMapping(String code, String label) {
        return new PurchaseCardMapping(code, label, 0, 0, 0.0, "", 0.0, 0, false, PurchaseCardMappingStatus.OPEN);
    }
}
