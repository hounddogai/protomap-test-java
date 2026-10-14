package com.acme.finance.taxops.nexus.target;

/** One step of the legacy nexus entry calculation. */
public interface LegacyNexusEntryFactor {
    String describe();

    double adjust(LegacyNexusEntry item, double value);
}
