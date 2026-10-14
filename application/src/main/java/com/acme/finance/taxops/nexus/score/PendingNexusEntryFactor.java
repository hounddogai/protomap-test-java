package com.acme.finance.taxops.nexus.score;

/** One step of the pending nexus entry calculation. */
public interface PendingNexusEntryFactor {
    String describe();

    double adjust(PendingNexusEntry item, double value);
}
