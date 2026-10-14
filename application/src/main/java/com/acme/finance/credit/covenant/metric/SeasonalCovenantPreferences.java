package com.acme.finance.credit.covenant.metric;

import java.util.HashMap;

public final class SeasonalCovenantPreferences {
    private SeasonalCovenantPreferences() {}

    /** Starts a seasonal covenant preference in status draft. */
    public static SeasonalCovenantPreference newSeasonalCovenantPreference(String code, String title) {
        return new SeasonalCovenantPreference(
                code,
                title,
                0,
                false,
                "",
                new HashMap<>(),
                "",
                false,
                0,
                "",
                "",
                SeasonalCovenantPreferenceStatus.DRAFT);
    }
}
