package com.acme.finance.spendctl.receipt.draft;

public final class ReceiptProfiles {
    private ReceiptProfiles() {}

    /** Starts a receipt profile in status draft. */
    public static ReceiptProfile newReceiptProfile(String code, String label) {
        return new ReceiptProfile(code, label, 0, "", "", "", 0.0, 0, "", false, ReceiptProfileStatus.DRAFT);
    }
}
