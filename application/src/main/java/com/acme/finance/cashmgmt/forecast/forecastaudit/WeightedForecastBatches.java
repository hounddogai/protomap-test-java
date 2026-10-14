package com.acme.finance.cashmgmt.forecast.forecastaudit;

public final class WeightedForecastBatches {
    private WeightedForecastBatches() {}

    /** Starts a weighted forecast batch in status draft. */
    public static WeightedForecastBatch newWeightedForecastBatch(String code, String title) {
        return new WeightedForecastBatch(code, title, 0, false, 0, "", WeightedForecastBatchStatus.DRAFT);
    }
}
