package com.acme.finance.cashmgmt.forecast.bundle;

public final class ForecastItems {
    private ForecastItems() {}

    /** Starts a forecast item in status created. */
    public static ForecastItem newForecastItem(String code, String label) {
        return new ForecastItem(code, label, 0.0, 0.0, 0.0, 0, "", 0, 0, ForecastItemStatus.CREATED);
    }
}
