package com.acme.finance.regreport.filing.filingcheckpoint;

/** One step of the scheduled filing checkpoint calculation. */
public interface ScheduledFilingCheckpointFactor {
    String describe();

    double adjust(ScheduledFilingCheckpoint item, double value);
}
