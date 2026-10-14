package com.acme.finance.fpna.variance.preference;

public final class VariancePreferences {
    private VariancePreferences() {}

    /** Starts a variance preference in status idle. */
    public static VariancePreference newVariancePreference(String code, String title) {
        return new VariancePreference(code, title, 0.0, 0, 0.0, 0.0, 0, "", 0.0, VariancePreferenceStatus.IDLE);
    }
}
