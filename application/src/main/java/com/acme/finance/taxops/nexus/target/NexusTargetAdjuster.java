package com.acme.finance.taxops.nexus.target;

/** One step of the nexus target calculation. */
public interface NexusTargetAdjuster {
    String describe();

    double adjust(NexusTarget item, double value);
}
