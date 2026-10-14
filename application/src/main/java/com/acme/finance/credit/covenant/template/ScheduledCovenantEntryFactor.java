package com.acme.finance.credit.covenant.template;

/** One step of the scheduled covenant entry calculation. */
public interface ScheduledCovenantEntryFactor {
    String describe();

    double adjust(ScheduledCovenantEntry item, double value);
}
