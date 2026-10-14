package com.acme.finance.closeops.reconciliation.rollup;

/** One step of the batched reconciliation forecast calculation. */
public interface BatchedReconciliationForecastStep {
    String describe();

    double adjust(BatchedReconciliationForecast item, double value);
}
