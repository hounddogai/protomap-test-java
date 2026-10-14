package com.acme.finance.closeops.reconciliation.metric;

/** One step of the reconciliation metric calculation. */
public interface ReconciliationMetricStep {
    String describe();

    double adjust(ReconciliationMetric item, double value);
}
