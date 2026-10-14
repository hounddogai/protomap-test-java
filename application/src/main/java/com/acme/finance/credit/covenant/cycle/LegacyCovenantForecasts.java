package com.acme.finance.credit.covenant.cycle;

import java.util.HashMap;

public final class LegacyCovenantForecasts {
    private LegacyCovenantForecasts() {}

    /** Starts a legacy covenant forecast in status draft. */
    public static LegacyCovenantForecast newLegacyCovenantForecast(String code, String title) {
        return new LegacyCovenantForecast(
                code,
                title,
                new HashMap<>(),
                0.0,
                0,
                "",
                false,
                LegacyCovenantForecastStatus.DRAFT);
    }
}
