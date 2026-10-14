package com.acme.finance.regreport.filing.snapshot;

public final class FilingPreferences {
    private FilingPreferences() {}

    /** Starts a filing preference in status proposed. */
    public static FilingPreference newFilingPreference(String code, String label) {
        return new FilingPreference(code, label, 0, "", 0, "", "", 0, "", FilingPreferenceStatus.PROPOSED);
    }
}
