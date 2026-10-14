package com.acme.finance.taxops.taxreturn.preference;

public final class TaxReturnPreferences {
    private TaxReturnPreferences() {}

    /** Starts a tax return preference in status open. */
    public static TaxReturnPreference newTaxReturnPreference(String code, String title) {
        return new TaxReturnPreference(code, title, 0, "", "", 0.0, TaxReturnPreferenceStatus.OPEN);
    }
}
