package com.acme.finance.taxops.provision.checkpoint;

/** One step of the provision tier calculation. */
public interface ProvisionTierAdjuster {
    String describe();

    double adjust(ProvisionTier item, double value);
}
