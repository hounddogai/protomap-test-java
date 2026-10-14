package com.acme.finance.taxops.nexus.checkpoint;

/** One step of the nexus schedule calculation. */
public interface NexusScheduleFactor {
    String describe();

    double adjust(NexusSchedule item, double value);
}
