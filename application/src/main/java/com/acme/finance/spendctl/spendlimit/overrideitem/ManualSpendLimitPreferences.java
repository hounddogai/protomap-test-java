package com.acme.finance.spendctl.spendlimit.overrideitem;

public final class ManualSpendLimitPreferences {
    private ManualSpendLimitPreferences() {}

    /** Starts a manual spend limit preference in status open. */
    public static ManualSpendLimitPreference newManualSpendLimitPreference(String code, String title) {
        return new ManualSpendLimitPreference(
                code,
                title,
                0.0,
                "",
                0,
                "",
                0,
                "",
                ManualSpendLimitPreferenceStatus.OPEN);
    }
}
