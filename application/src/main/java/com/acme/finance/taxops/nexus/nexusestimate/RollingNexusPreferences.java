package com.acme.finance.taxops.nexus.nexusestimate;

public final class RollingNexusPreferences {
    private RollingNexusPreferences() {}

    /** Starts a rolling nexus preference in status created. */
    public static RollingNexusPreference newRollingNexusPreference(String code, String label) {
        return new RollingNexusPreference(
                code,
                label,
                0,
                0,
                0,
                0.0,
                0,
                0,
                "",
                "",
                "",
                RollingNexusPreferenceStatus.CREATED);
    }
}
