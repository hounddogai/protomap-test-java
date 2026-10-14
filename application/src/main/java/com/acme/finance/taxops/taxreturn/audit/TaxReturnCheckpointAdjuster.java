package com.acme.finance.taxops.taxreturn.audit;

/** One step of the tax return checkpoint calculation. */
public interface TaxReturnCheckpointAdjuster {
    String describe();

    double adjust(TaxReturnCheckpoint item, double value);
}
