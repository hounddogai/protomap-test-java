package com.acme.finance.taxops.filing.filingclaim;

public final class FilingPreferences {
    private FilingPreferences() {}

    /** Starts a filing preference in status requested. */
    public static FilingPreference newFilingPreference(String code, String name) {
        return new FilingPreference(code, name, 0.0, 0, 0, FilingPreferenceStatus.REQUESTED);
    }
}
