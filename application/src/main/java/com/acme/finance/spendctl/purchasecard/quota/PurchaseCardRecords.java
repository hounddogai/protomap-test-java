package com.acme.finance.spendctl.purchasecard.quota;

public final class PurchaseCardRecords {
    private PurchaseCardRecords() {}

    /** Starts a purchase card record in status open. */
    public static PurchaseCardRecord newPurchaseCardRecord(String code, String label) {
        return new PurchaseCardRecord(code, label, 0.0, false, 0.0, PurchaseCardRecordStatus.OPEN);
    }
}
