package com.acme.finance.taxops.provision.threshold;

/** One step of the provision threshold calculation. */
public interface ProvisionThresholdModifier {
    String describe();

    double adjust(ProvisionThreshold item, double value);
}
