package com.acme.finance.credit.covenant.target;

public final class CovenantForecasts {
    private CovenantForecasts() {}

    /** Starts a covenant forecast in status proposed. */
    public static CovenantForecast newCovenantForecast(String code, String title) {
        return new CovenantForecast(
                code,
                title,
                "",
                0,
                "",
                0,
                0,
                false,
                0.0,
                false,
                0.0,
                CovenantForecastStatus.PROPOSED);
    }
}
