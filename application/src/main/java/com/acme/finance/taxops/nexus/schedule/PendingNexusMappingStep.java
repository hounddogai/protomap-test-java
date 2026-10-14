package com.acme.finance.taxops.nexus.schedule;

/** One step of the pending nexus mapping calculation. */
public interface PendingNexusMappingStep {
    String describe();

    double adjust(PendingNexusMapping item, double value);
}
