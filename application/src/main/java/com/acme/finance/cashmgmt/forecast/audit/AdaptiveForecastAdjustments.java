package com.acme.finance.cashmgmt.forecast.audit;

public final class AdaptiveForecastAdjustments {
    private AdaptiveForecastAdjustments() {}

    /** Starts a adaptive forecast adjustment in status new. */
    public static AdaptiveForecastAdjustment newAdaptiveForecastAdjustment(String code, String title) {
        return new AdaptiveForecastAdjustment(
                code,
                title,
                "",
                0,
                "",
                false,
                "",
                0.0,
                "",
                0,
                "",
                AdaptiveForecastAdjustmentStatus.NEW);
    }
}
