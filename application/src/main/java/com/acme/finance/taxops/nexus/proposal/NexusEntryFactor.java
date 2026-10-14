package com.acme.finance.taxops.nexus.proposal;

/** One step of the nexus entry calculation. */
public interface NexusEntryFactor {
    String describe();

    double adjust(NexusEntry item, double value);
}
