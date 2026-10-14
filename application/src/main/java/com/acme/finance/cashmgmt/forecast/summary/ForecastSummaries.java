package com.acme.finance.cashmgmt.forecast.summary;

public final class ForecastSummaries {
    private ForecastSummaries() {}

    /** Starts a forecast summary in status open. */
    public static ForecastSummary newForecastSummary(String code, String title) {
        return new ForecastSummary(code, title, "", 0.0, 0.0, "", "", ForecastSummaryStatus.OPEN);
    }
}
