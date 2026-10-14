package com.acme.finance.taxops.taxlot.forecast;

/** One step of the scheduled tax lot checkpoint calculation. */
public interface ScheduledTaxLotCheckpointAdjuster {
    String describe();

    double adjust(ScheduledTaxLotCheckpoint item, double value);
}
