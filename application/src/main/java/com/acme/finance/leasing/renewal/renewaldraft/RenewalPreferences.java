package com.acme.finance.leasing.renewal.renewaldraft;

public final class RenewalPreferences {
    private RenewalPreferences() {}

    /** Starts a renewal preference in status proposed. */
    public static RenewalPreference newRenewalPreference(String code, String name) {
        return new RenewalPreference(code, name, "", "", 0, "", 0.0, 0.0, "", "", RenewalPreferenceStatus.PROPOSED);
    }
}
