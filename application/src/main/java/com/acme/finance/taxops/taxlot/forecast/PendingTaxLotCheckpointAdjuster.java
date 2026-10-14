package com.acme.finance.taxops.taxlot.forecast;

/** One step of the pending tax lot checkpoint calculation. */
public interface PendingTaxLotCheckpointAdjuster {
    String describe();

    double adjust(PendingTaxLotCheckpoint item, double value);
}
