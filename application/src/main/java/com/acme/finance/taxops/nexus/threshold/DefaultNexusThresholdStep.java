package com.acme.finance.taxops.nexus.threshold;

/** One step of the default nexus threshold calculation. */
public interface DefaultNexusThresholdStep {
    String describe();

    double adjust(DefaultNexusThreshold item, double value);
}
