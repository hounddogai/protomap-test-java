package com.acme.finance.spendctl.receipt.quota;

public final class ReceiptTiers {
    private ReceiptTiers() {}

    /** Starts a receipt tier in status created. */
    public static ReceiptTier newReceiptTier(String code, String label) {
        return new ReceiptTier(code, label, 0, 0, 0.0, "", false, 0.0, 0, 0.0, ReceiptTierStatus.CREATED);
    }
}
