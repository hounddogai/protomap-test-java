package com.acme.finance.taxops.provision.metric;

/** One step of the pending provision metric calculation. */
public interface PendingProvisionMetricStep {
    String describe();

    double adjust(PendingProvisionMetric item, double value);
}
