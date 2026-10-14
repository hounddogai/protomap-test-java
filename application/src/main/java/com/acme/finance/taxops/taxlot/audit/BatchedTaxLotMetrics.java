package com.acme.finance.taxops.taxlot.audit;

public final class BatchedTaxLotMetrics {
    private BatchedTaxLotMetrics() {}

    /** Starts a batched tax lot metric in status planned. */
    public static BatchedTaxLotMetric newBatchedTaxLotMetric(String code, String label) {
        return new BatchedTaxLotMetric(
                code,
                label,
                0,
                false,
                "",
                0.0,
                "",
                "",
                "",
                0,
                BatchedTaxLotMetricStatus.PLANNED);
    }
}
