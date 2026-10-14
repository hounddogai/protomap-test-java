package com.acme.finance.spendctl.spendlimit.notice;

public final class RollingSpendLimitPreferences {
    private RollingSpendLimitPreferences() {}

    /** Starts a rolling spend limit preference in status draft. */
    public static RollingSpendLimitPreference newRollingSpendLimitPreference(String code, String label) {
        return new RollingSpendLimitPreference(
                code,
                label,
                0.0,
                0.0,
                0,
                false,
                RollingSpendLimitPreferenceStatus.DRAFT);
    }
}
