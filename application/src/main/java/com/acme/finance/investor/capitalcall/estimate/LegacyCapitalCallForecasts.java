package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;

public final class LegacyCapitalCallForecasts {
    private LegacyCapitalCallForecasts() {}

    /** Starts a legacy capital call forecast in status proposed. */
    public static LegacyCapitalCallForecast newLegacyCapitalCallForecast(String code, String title) {
        return new LegacyCapitalCallForecast(
                code,
                title,
                "",
                0,
                "",
                new ArrayList<>(),
                0,
                false,
                "",
                0,
                "",
                LegacyCapitalCallForecastStatus.PROPOSED);
    }
}
