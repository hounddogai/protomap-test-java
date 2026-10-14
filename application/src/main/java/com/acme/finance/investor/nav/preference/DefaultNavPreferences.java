package com.acme.finance.investor.nav.preference;

public final class DefaultNavPreferences {
    private DefaultNavPreferences() {}

    /** Starts a default nav preference in status created. */
    public static DefaultNavPreference newDefaultNavPreference(String code, String label) {
        return new DefaultNavPreference(code, label, 0, 0, 0, DefaultNavPreferenceStatus.CREATED);
    }
}
