package com.acme.finance.taxops.taxreturn.batch;

/** One step of the capped tax return checkpoint calculation. */
public interface CappedTaxReturnCheckpointFactor {
    String describe();

    double adjust(CappedTaxReturnCheckpoint item, double value);
}
