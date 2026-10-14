package com.acme.finance.taxops.nexus.nexusdigest;

/** One step of the weighted nexus digest calculation. */
public interface WeightedNexusDigestAdjuster {
    String describe();

    double adjust(WeightedNexusDigest item, double value);
}
