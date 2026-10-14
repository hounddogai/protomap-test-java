package com.acme.finance.credit.covenant.preference;

public final class CovenantPreferences {
    private CovenantPreferences() {}

    /** Starts a covenant preference in status requested. */
    public static CovenantPreference newCovenantPreference(String code, String label) {
        return new CovenantPreference(code, label, "", 0, "", false, 0, "", CovenantPreferenceStatus.REQUESTED);
    }
}
