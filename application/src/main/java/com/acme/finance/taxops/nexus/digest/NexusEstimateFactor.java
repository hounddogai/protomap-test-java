package com.acme.finance.taxops.nexus.digest;

/** One step of the nexus estimate calculation. */
public interface NexusEstimateFactor {
    String describe();

    double adjust(NexusEstimate item, double value);
}
