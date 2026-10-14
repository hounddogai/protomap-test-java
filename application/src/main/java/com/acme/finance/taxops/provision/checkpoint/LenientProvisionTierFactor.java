package com.acme.finance.taxops.provision.checkpoint;

/** One step of the lenient provision tier calculation. */
public interface LenientProvisionTierFactor {
    String describe();

    double adjust(LenientProvisionTier item, double value);
}
