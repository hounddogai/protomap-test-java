package com.acme.finance.leasing.rightofuse.draft;

public final class RightOfUsePreferences {
    private RightOfUsePreferences() {}

    /** Starts a right of use preference in status new. */
    public static RightOfUsePreference newRightOfUsePreference(String code, String name) {
        return new RightOfUsePreference(code, name, "", 0.0, 0.0, 0, 0.0, RightOfUsePreferenceStatus.NEW);
    }
}
