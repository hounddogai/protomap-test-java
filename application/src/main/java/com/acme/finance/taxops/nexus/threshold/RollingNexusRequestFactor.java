package com.acme.finance.taxops.nexus.threshold;

/** One step of the rolling nexus request calculation. */
public interface RollingNexusRequestFactor {
    String describe();

    double adjust(RollingNexusRequest item, double value);
}
