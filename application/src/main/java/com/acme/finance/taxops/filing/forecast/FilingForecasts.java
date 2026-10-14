package com.acme.finance.taxops.filing.forecast;

public final class FilingForecasts {
    private FilingForecasts() {}

    /** Starts a filing forecast in status idle. */
    public static FilingForecast newFilingForecast(String code, String label) {
        return new FilingForecast(code, label, "", 0, "", 0.0, false, 0.0, FilingForecastStatus.IDLE);
    }
}
