package com.acme.finance.cashmgmt.forecast.segment;

public final class ForecastEstimates {
    private ForecastEstimates() {}

    /** Starts a forecast estimate in status created. */
    public static ForecastEstimate newForecastEstimate(String code, String title) {
        return new ForecastEstimate(code, title, false, 0, "", ForecastEstimateStatus.CREATED);
    }
}
