package com.acme.finance.spendctl.purchasecard.preference;

public final class PurchaseCardEntries {
    private PurchaseCardEntries() {}

    /** Starts a purchase card entry in status planned. */
    public static PurchaseCardEntry newPurchaseCardEntry(String code, String title) {
        return new PurchaseCardEntry(code, title, "", false, "", 0, 0, "", 0, 0, "", PurchaseCardEntryStatus.PLANNED);
    }
}
