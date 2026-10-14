package com.acme.finance.spendctl.spendlimit.preference;

public final class SpendLimitPreferences {
    private SpendLimitPreferences() {}

    /** Starts a spend limit preference in status idle. */
    public static SpendLimitPreference newSpendLimitPreference(String code, String title) {
        return new SpendLimitPreference(
                code,
                title,
                "",
                0.0,
                0,
                0.0,
                "",
                "",
                0.0,
                0.0,
                "",
                SpendLimitPreferenceStatus.IDLE);
    }
}
