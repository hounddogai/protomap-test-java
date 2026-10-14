package com.acme.finance.regreport.statutoryreturn.returnestimate;

public final class StrictStatutoryReturnForecasts {
    private StrictStatutoryReturnForecasts() {}

    /** Starts a strict statutory return forecast in status new. */
    public static StrictStatutoryReturnForecast newStrictStatutoryReturnForecast(String code, String title) {
        return new StrictStatutoryReturnForecast(
                code,
                title,
                0.0,
                "",
                "",
                "",
                "",
                "",
                0.0,
                StrictStatutoryReturnForecastStatus.NEW);
    }
}
