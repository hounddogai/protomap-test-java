package com.acme.finance.taxops.nexus.nexusdigest;

/** One step of the capped nexus window calculation. */
public interface CappedNexusWindowFactor {
    String describe();

    double adjust(CappedNexusWindow item, double value);
}
