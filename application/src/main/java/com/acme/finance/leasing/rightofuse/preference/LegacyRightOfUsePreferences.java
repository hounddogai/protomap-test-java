package com.acme.finance.leasing.rightofuse.preference;

public final class LegacyRightOfUsePreferences {
    private LegacyRightOfUsePreferences() {}

    /** Starts a legacy right of use preference in status open. */
    public static LegacyRightOfUsePreference newLegacyRightOfUsePreference(String code, String title) {
        return new LegacyRightOfUsePreference(code, title, "", 0.0, false, LegacyRightOfUsePreferenceStatus.OPEN);
    }
}
