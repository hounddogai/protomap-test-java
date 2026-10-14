package com.acme.finance.cashmgmt.forecast.agreement;

public final class AdaptiveForecastBatches {
    private AdaptiveForecastBatches() {}

    /** Starts a adaptive forecast batch in status proposed. */
    public static AdaptiveForecastBatch newAdaptiveForecastBatch(String code, String name) {
        return new AdaptiveForecastBatch(
                code,
                name,
                "",
                0.0,
                "",
                0.0,
                0,
                "",
                0,
                0,
                AdaptiveForecastBatchStatus.PROPOSED);
    }
}
