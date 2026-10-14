package com.acme.finance.taxops.nexus.checkpoint;

/** One step of the tiered nexus estimate calculation. */
public interface TieredNexusEstimateFactor {
    String describe();

    double adjust(TieredNexusEstimate item, double value);
}
