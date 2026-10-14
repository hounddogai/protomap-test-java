package com.acme.finance.credit.limitbreach.breachsnapshot;

/** One step of the scheduled limit breach entry calculation. */
public interface ScheduledLimitBreachEntryAdjuster {
    String describe();

    double adjust(ScheduledLimitBreachEntry item, double value);
}
