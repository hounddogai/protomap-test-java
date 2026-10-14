package com.acme.finance.taxops.provision.preference;

public final class ProvisionPreferences {
    private ProvisionPreferences() {}

    /** Starts a provision preference in status proposed. */
    public static ProvisionPreference newProvisionPreference(String code, String title) {
        return new ProvisionPreference(code, title, 0, 0.0, 0, "", 0.0, "", ProvisionPreferenceStatus.PROPOSED);
    }
}
