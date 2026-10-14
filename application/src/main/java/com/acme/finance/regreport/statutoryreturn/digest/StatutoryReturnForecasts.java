package com.acme.finance.regreport.statutoryreturn.digest;

public final class StatutoryReturnForecasts {
    private StatutoryReturnForecasts() {}

    /** Starts a statutory return forecast in status requested. */
    public static StatutoryReturnForecast newStatutoryReturnForecast(String code, String title) {
        return new StatutoryReturnForecast(
                code,
                title,
                0,
                0,
                0.0,
                "",
                "",
                0.0,
                0,
                0.0,
                0,
                StatutoryReturnForecastStatus.REQUESTED);
    }
}
