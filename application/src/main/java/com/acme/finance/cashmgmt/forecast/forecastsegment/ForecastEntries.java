package com.acme.finance.cashmgmt.forecast.forecastsegment;

public final class ForecastEntries {
    private ForecastEntries() {}

    /** Starts a forecast entry in status planned. */
    public static ForecastEntry newForecastEntry(String code, String name) {
        return new ForecastEntry(code, name, 0, 0, 0, 0.0, 0, false, 0.0, 0.0, ForecastEntryStatus.PLANNED);
    }
}
