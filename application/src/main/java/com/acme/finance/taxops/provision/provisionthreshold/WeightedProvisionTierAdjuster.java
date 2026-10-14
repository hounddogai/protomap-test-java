package com.acme.finance.taxops.provision.provisionthreshold;

/** One step of the weighted provision tier calculation. */
public interface WeightedProvisionTierAdjuster {
    String describe();

    double adjust(WeightedProvisionTier item, double value);
}
