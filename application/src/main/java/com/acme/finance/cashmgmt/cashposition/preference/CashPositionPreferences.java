package com.acme.finance.cashmgmt.cashposition.preference;

public final class CashPositionPreferences {
    private CashPositionPreferences() {}

    /** Starts a cash position preference in status idle. */
    public static CashPositionPreference newCashPositionPreference(String code, String label) {
        return new CashPositionPreference(
                code,
                label,
                "",
                0,
                "",
                "",
                0.0,
                "",
                0.0,
                "",
                CashPositionPreferenceStatus.IDLE);
    }
}
