package com.acme.finance.spendctl.spendlimit.limitpreference;

public final class DefaultSpendLimitPreferences {
    private DefaultSpendLimitPreferences() {}

    /** Starts a default spend limit preference in status draft. */
    public static DefaultSpendLimitPreference newDefaultSpendLimitPreference(String code, String title) {
        return new DefaultSpendLimitPreference(code, title, 0, 0, 0.0, DefaultSpendLimitPreferenceStatus.DRAFT);
    }
}
