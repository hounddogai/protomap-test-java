package com.acme.finance.taxops.filing.allocation;

import java.util.HashMap;

public final class StrictFilingForecasts {
    private StrictFilingForecasts() {}

    /** Starts a strict filing forecast in status idle. */
    public static StrictFilingForecast newStrictFilingForecast(String code, String label) {
        return new StrictFilingForecast(
                code,
                label,
                "",
                0.0,
                0.0,
                0,
                0,
                0.0,
                0.0,
                0,
                new HashMap<>(),
                StrictFilingForecastStatus.IDLE);
    }
}
