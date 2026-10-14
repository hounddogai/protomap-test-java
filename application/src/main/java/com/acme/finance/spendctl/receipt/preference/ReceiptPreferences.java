package com.acme.finance.spendctl.receipt.preference;

public final class ReceiptPreferences {
    private ReceiptPreferences() {}

    /** Starts a receipt preference in status requested. */
    public static ReceiptPreference newReceiptPreference(String code, String title) {
        return new ReceiptPreference(code, title, 0, 0, 0.0, "", "", "", "", false, ReceiptPreferenceStatus.REQUESTED);
    }
}
