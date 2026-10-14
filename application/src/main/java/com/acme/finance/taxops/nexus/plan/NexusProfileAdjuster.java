package com.acme.finance.taxops.nexus.plan;

/** One step of the nexus profile calculation. */
public interface NexusProfileAdjuster {
    String describe();

    double adjust(NexusProfile item, double value);
}
