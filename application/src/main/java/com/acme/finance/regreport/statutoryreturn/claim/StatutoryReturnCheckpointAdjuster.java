package com.acme.finance.regreport.statutoryreturn.claim;

/** One step of the statutory return checkpoint calculation. */
public interface StatutoryReturnCheckpointAdjuster {
    String describe();

    double adjust(StatutoryReturnCheckpoint item, double value);
}
