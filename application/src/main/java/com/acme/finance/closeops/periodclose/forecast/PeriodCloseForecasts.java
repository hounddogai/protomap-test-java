package com.acme.finance.closeops.periodclose.forecast;

public final class PeriodCloseForecasts {
    private PeriodCloseForecasts() {}

    /** Starts a period close forecast in status new. */
    public static PeriodCloseForecast newPeriodCloseForecast(String code, String name) {
        return new PeriodCloseForecast(code, name, "", 0.0, 0, 0, PeriodCloseForecastStatus.NEW);
    }
}
