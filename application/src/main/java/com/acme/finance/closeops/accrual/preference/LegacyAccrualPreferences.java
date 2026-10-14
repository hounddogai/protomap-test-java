package com.acme.finance.closeops.accrual.preference;

public final class LegacyAccrualPreferences {
    private LegacyAccrualPreferences() {}

    /** Starts a legacy accrual preference in status planned. */
    public static LegacyAccrualPreference newLegacyAccrualPreference(String code, String label) {
        return new LegacyAccrualPreference(
                code,
                label,
                0,
                0.0,
                "",
                "",
                0,
                0.0,
                "",
                0,
                LegacyAccrualPreferenceStatus.PLANNED);
    }
}
