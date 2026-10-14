package com.acme.finance.closeops.periodclose.closeallocation;

/** One step of the scheduled period close record calculation. */
public interface ScheduledPeriodCloseRecordStep {
    String describe();

    double adjust(ScheduledPeriodCloseRecord item, double value);
}
