package com.acme.finance.taxops.nexus.nexusestimate;

/** One step of the nexus bundle calculation. */
public interface NexusBundleAdjuster {
    String describe();

    double adjust(NexusBundle item, double value);
}
