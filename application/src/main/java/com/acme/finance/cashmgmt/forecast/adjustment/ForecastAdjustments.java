package com.acme.finance.cashmgmt.forecast.adjustment;

public final class ForecastAdjustments {
    private ForecastAdjustments() {}

    /** Starts a forecast adjustment in status created. */
    public static ForecastAdjustment newForecastAdjustment(String code, String label) {
        return new ForecastAdjustment(code, label, "", 0, 0, 0.0, 0.0, 0, "", "", ForecastAdjustmentStatus.CREATED);
    }
}
