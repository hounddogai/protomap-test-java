package com.acme.finance.taxops.provision.provisionpreference;

public final class RollingProvisionPreferences {
    private RollingProvisionPreferences() {}

    /** Starts a rolling provision preference in status created. */
    public static RollingProvisionPreference newRollingProvisionPreference(String code, String title) {
        return new RollingProvisionPreference(
                code,
                title,
                0,
                0.0,
                0.0,
                "",
                0.0,
                RollingProvisionPreferenceStatus.CREATED);
    }
}
