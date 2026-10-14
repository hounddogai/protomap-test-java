package com.acme.finance.taxops.nexus.adjustment;

/** One step of the rolling nexus mapping calculation. */
public interface RollingNexusMappingFactor {
    String describe();

    double adjust(RollingNexusMapping item, double value);
}
