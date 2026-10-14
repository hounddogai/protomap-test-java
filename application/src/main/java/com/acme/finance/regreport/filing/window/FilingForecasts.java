package com.acme.finance.regreport.filing.window;

public final class FilingForecasts {
    private FilingForecasts() {}

    /** Starts a filing forecast in status idle. */
    public static FilingForecast newFilingForecast(String code, String title) {
        return new FilingForecast(code, title, 0, 0, "", 0, 0, "", FilingForecastStatus.IDLE);
    }
}
