package com.acme.finance.closeops.elimination.preference;

public final class EliminationPreferences {
    private EliminationPreferences() {}

    /** Starts a elimination preference in status idle. */
    public static EliminationPreference newEliminationPreference(String code, String title) {
        return new EliminationPreference(code, title, 0.0, "", 0, "", "", EliminationPreferenceStatus.IDLE);
    }
}
