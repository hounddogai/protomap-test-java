package com.acme.finance.closeops.reconciliation.rollup;

public final class BatchedReconciliationForecasts {
    private BatchedReconciliationForecasts() {}

    /** Starts a batched reconciliation forecast in status idle. */
    public static BatchedReconciliationForecast newBatchedReconciliationForecast(String code, String label) {
        return new BatchedReconciliationForecast(
                code,
                label,
                "",
                "",
                0.0,
                0,
                "",
                0,
                0,
                0,
                BatchedReconciliationForecastStatus.IDLE);
    }
}
