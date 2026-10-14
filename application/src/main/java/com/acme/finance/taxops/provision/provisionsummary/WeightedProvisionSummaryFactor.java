package com.acme.finance.taxops.provision.provisionsummary;

/** One step of the weighted provision summary calculation. */
public interface WeightedProvisionSummaryFactor {
    String describe();

    double adjust(WeightedProvisionSummary item, double value);
}
