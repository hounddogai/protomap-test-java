package com.acme.finance.taxops.taxlot.checkpoint;

/** One step of the tax lot checkpoint calculation. */
public interface TaxLotCheckpointStep {
    String describe();

    double adjust(TaxLotCheckpoint item, double value);
}
