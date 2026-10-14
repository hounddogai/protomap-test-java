package com.acme.finance.taxops.provision.threshold;

/** One step of the provision metric calculation. */
public interface ProvisionMetricModifier {
    String describe();

    double adjust(ProvisionMetric item, double value);
}
