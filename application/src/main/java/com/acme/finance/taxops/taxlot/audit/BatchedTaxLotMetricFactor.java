package com.acme.finance.taxops.taxlot.audit;

/** One step of the batched tax lot metric calculation. */
public interface BatchedTaxLotMetricFactor {
    String describe();

    double adjust(BatchedTaxLotMetric item, double value);
}
