package com.acme.finance.investor.capitalcall.forecast;

public final class AdaptiveCapitalCallForecasts {
    private AdaptiveCapitalCallForecasts() {}

    /** Starts a adaptive capital call forecast in status open. */
    public static AdaptiveCapitalCallForecast newAdaptiveCapitalCallForecast(String code, String title) {
        return new AdaptiveCapitalCallForecast(
                code,
                title,
                0,
                0.0,
                0,
                "",
                0,
                0.0,
                AdaptiveCapitalCallForecastStatus.OPEN);
    }
}
