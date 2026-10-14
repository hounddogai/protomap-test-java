package com.acme.finance.taxops.nexus.plan;

/** One step of the nexus mapping calculation. */
public interface NexusMappingStep {
    String describe();

    double adjust(NexusMapping item, double value);
}
