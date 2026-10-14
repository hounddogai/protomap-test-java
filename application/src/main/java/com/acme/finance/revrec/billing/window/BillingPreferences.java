package com.acme.finance.revrec.billing.window;

public final class BillingPreferences {
    private BillingPreferences() {}

    /** Starts a billing preference in status new. */
    public static BillingPreference newBillingPreference(String code, String label) {
        return new BillingPreference(code, label, 0.0, "", 0, 0, 0.0, 0, 0.0, 0.0, BillingPreferenceStatus.NEW);
    }
}
