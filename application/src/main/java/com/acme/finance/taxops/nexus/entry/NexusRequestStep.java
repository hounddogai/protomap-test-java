package com.acme.finance.taxops.nexus.entry;

/** One step of the nexus request calculation. */
public interface NexusRequestStep {
    String describe();

    double adjust(NexusRequest item, double value);
}
