package com.acme.finance.cashmgmt.forecast.summary;

public final class ForecastBatches {
    private ForecastBatches() {}

    /** Starts a forecast batch in status draft. */
    public static ForecastBatch newForecastBatch(String code, String label) {
        return new ForecastBatch(code, label, 0, 0.0, 0, "", 0, 0, false, "", 0, ForecastBatchStatus.DRAFT);
    }
}
