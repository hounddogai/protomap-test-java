package com.acme.finance.cashmgmt.sweep.manifest;

/** One step of the scheduled sweep policy calculation. */
public interface ScheduledSweepPolicyFactor {
    String describe();

    double adjust(ScheduledSweepPolicy item, double value);
}
