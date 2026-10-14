package com.acme.finance.taxops.nexus.estimate;

import java.util.HashMap;

public final class NexusPreferences {
    private NexusPreferences() {}

    /** Starts a nexus preference in status draft. */
    public static NexusPreference newNexusPreference(String code, String label) {
        return new NexusPreference(
                code,
                label,
                0,
                false,
                0.0,
                0,
                new HashMap<>(),
                0.0,
                0,
                "",
                0,
                NexusPreferenceStatus.DRAFT);
    }
}
