package com.acme.finance.closeops.accrual.policy;

public final class AccrualPreferences {
    private AccrualPreferences() {}

    /** Starts a accrual preference in status new. */
    public static AccrualPreference newAccrualPreference(String code, String title) {
        return new AccrualPreference(code, title, 0, 0, "", "", AccrualPreferenceStatus.NEW);
    }
}
