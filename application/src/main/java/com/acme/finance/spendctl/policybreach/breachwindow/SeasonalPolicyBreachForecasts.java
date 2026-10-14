package com.acme.finance.spendctl.policybreach.breachwindow;

public final class SeasonalPolicyBreachForecasts {
    private SeasonalPolicyBreachForecasts() {}

    /** Starts a seasonal policy breach forecast in status idle. */
    public static SeasonalPolicyBreachForecast newSeasonalPolicyBreachForecast(String code, String name) {
        return new SeasonalPolicyBreachForecast(
                code,
                name,
                0.0,
                0,
                0,
                0.0,
                0,
                0.0,
                0.0,
                0,
                0.0,
                SeasonalPolicyBreachForecastStatus.IDLE);
    }
}
