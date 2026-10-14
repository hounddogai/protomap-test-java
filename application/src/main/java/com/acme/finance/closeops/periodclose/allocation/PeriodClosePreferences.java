package com.acme.finance.closeops.periodclose.allocation;

public final class PeriodClosePreferences {
    private PeriodClosePreferences() {}

    /** Starts a period close preference in status open. */
    public static PeriodClosePreference newPeriodClosePreference(String code, String label) {
        return new PeriodClosePreference(code, label, 0, 0, 0.0, "", 0, 0.0, "", PeriodClosePreferenceStatus.OPEN);
    }
}
