package com.acme.finance.investor.capitalcall.tier;

public final class CapitalCallForecasts {
    private CapitalCallForecasts() {}

    /** Starts a capital call forecast in status proposed. */
    public static CapitalCallForecast newCapitalCallForecast(String code, String label) {
        return new CapitalCallForecast(code, label, 0, 0.0, "", 0, "", 0, 0, CapitalCallForecastStatus.PROPOSED);
    }
}
