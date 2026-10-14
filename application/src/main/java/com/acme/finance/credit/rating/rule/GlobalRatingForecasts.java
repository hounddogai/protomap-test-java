package com.acme.finance.credit.rating.rule;

import java.util.HashMap;

public final class GlobalRatingForecasts {
    private GlobalRatingForecasts() {}

    /** Starts a global rating forecast in status planned. */
    public static GlobalRatingForecast newGlobalRatingForecast(String code, String label) {
        return new GlobalRatingForecast(
                code,
                label,
                "",
                0.0,
                new HashMap<>(),
                0.0,
                "",
                "",
                0.0,
                "",
                0,
                GlobalRatingForecastStatus.PLANNED);
    }
}
