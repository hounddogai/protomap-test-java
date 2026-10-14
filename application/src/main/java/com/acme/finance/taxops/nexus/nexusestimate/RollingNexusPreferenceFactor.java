package com.acme.finance.taxops.nexus.nexusestimate;

/** One step of the rolling nexus preference calculation. */
public interface RollingNexusPreferenceFactor {
    String describe();

    double adjust(RollingNexusPreference item, double value);
}
