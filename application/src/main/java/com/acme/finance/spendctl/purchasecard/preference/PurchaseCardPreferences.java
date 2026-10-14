package com.acme.finance.spendctl.purchasecard.preference;

public final class PurchaseCardPreferences {
    private PurchaseCardPreferences() {}

    /** Starts a purchase card preference in status planned. */
    public static PurchaseCardPreference newPurchaseCardPreference(String code, String title) {
        return new PurchaseCardPreference(code, title, 0, "", "", PurchaseCardPreferenceStatus.PLANNED);
    }
}
