package com.acme.finance.taxops.nexus.target;

/** One step of the nexus rollup calculation. */
public interface NexusRollupStep {
    String describe();

    double adjust(NexusRollup item, double value);
}
