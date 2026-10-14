package com.acme.finance.revrec.schedule.globalschedulebatch;

public final class AdaptiveScheduleForecasts {
    private AdaptiveScheduleForecasts() {}

    /** Starts a adaptive schedule forecast in status requested. */
    public static AdaptiveScheduleForecast newAdaptiveScheduleForecast(String code, String name) {
        return new AdaptiveScheduleForecast(
                code,
                name,
                "",
                0.0,
                0,
                false,
                "",
                AdaptiveScheduleForecastStatus.REQUESTED);
    }
}
