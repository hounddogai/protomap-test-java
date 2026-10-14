package com.acme.finance.taxops.nexus.threshold;

/** One step of the tiered nexus profile calculation. */
public interface TieredNexusProfileModifier {
    String describe();

    double adjust(TieredNexusProfile item, double value);
}
