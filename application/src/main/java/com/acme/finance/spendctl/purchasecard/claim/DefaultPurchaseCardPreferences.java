package com.acme.finance.spendctl.purchasecard.claim;

public final class DefaultPurchaseCardPreferences {
    private DefaultPurchaseCardPreferences() {}

    /** Starts a default purchase card preference in status planned. */
    public static DefaultPurchaseCardPreference newDefaultPurchaseCardPreference(String code, String label) {
        return new DefaultPurchaseCardPreference(code, label, "", 0, "", DefaultPurchaseCardPreferenceStatus.PLANNED);
    }
}
