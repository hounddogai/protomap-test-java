package com.acme.finance.taxops.taxreturn.preference;

public final class StrictTaxReturnPreferences {
    private StrictTaxReturnPreferences() {}

    /** Starts a strict tax return preference in status open. */
    public static StrictTaxReturnPreference newStrictTaxReturnPreference(String code, String name) {
        return new StrictTaxReturnPreference(code, name, "", "", 0.0, 0, 0.0, StrictTaxReturnPreferenceStatus.OPEN);
    }
}
