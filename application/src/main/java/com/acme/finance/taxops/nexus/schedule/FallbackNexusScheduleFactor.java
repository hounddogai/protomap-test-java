package com.acme.finance.taxops.nexus.schedule;

/** One step of the fallback nexus schedule calculation. */
public interface FallbackNexusScheduleFactor {
    String describe();

    double adjust(FallbackNexusSchedule item, double value);
}
