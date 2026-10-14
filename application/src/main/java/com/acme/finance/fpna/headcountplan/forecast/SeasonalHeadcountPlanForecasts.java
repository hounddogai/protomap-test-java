package com.acme.finance.fpna.headcountplan.forecast;

public final class SeasonalHeadcountPlanForecasts {
    private SeasonalHeadcountPlanForecasts() {}

    /** Starts a seasonal headcount plan forecast in status idle. */
    public static SeasonalHeadcountPlanForecast newSeasonalHeadcountPlanForecast(String code, String name) {
        return new SeasonalHeadcountPlanForecast(
                code,
                name,
                "",
                "",
                "",
                "",
                "",
                "",
                "",
                0.0,
                SeasonalHeadcountPlanForecastStatus.IDLE);
    }
}
