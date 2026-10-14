package com.acme.finance.taxops.filing.estimate;

public final class GlobalFilingForecasts {
    private GlobalFilingForecasts() {}

    /** Starts a global filing forecast in status idle. */
    public static GlobalFilingForecast newGlobalFilingForecast(String code, String title) {
        return new GlobalFilingForecast(code, title, "", 0.0, "", 0.0, 0, 0, "", 0.0, GlobalFilingForecastStatus.IDLE);
    }
}
