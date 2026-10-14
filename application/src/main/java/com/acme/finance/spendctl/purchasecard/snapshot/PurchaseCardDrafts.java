package com.acme.finance.spendctl.purchasecard.snapshot;

public final class PurchaseCardDrafts {
    private PurchaseCardDrafts() {}

    /** Starts a purchase card draft in status idle. */
    public static PurchaseCardDraft newPurchaseCardDraft(String code, String label) {
        return new PurchaseCardDraft(code, label, 0, "", 0.0, 0, 0, PurchaseCardDraftStatus.IDLE);
    }
}
