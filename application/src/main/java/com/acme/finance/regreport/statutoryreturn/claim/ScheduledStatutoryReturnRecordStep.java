package com.acme.finance.regreport.statutoryreturn.claim;

/** One step of the scheduled statutory return record calculation. */
public interface ScheduledStatutoryReturnRecordStep {
    String describe();

    double adjust(ScheduledStatutoryReturnRecord item, double value);
}
