package com.acme.finance.revrec.schedule.agreement;

/** One step of the legacy schedule snapshot calculation. */
public interface LegacyScheduleSnapshotStep {
    String describe();

    double adjust(LegacyScheduleSnapshot item, double value);
}
