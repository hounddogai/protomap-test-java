package com.acme.finance.cashmgmt.bankstatement.quota;

import java.util.HashMap;

public final class SeasonalBankStatementPreferences {
    private SeasonalBankStatementPreferences() {}

    /** Starts a seasonal bank statement preference in status draft. */
    public static SeasonalBankStatementPreference newSeasonalBankStatementPreference(String code, String title) {
        return new SeasonalBankStatementPreference(
                code,
                title,
                "",
                "",
                new HashMap<>(),
                0,
                SeasonalBankStatementPreferenceStatus.DRAFT);
    }
}
