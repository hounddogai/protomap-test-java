package com.acme.finance.taxops.nexus.entry;

/** One step of the rolling nexus entry calculation. */
public interface RollingNexusEntryStep {
    String describe();

    double adjust(RollingNexusEntry item, double value);
}
