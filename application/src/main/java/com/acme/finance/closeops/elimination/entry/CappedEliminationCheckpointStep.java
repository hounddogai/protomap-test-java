package com.acme.finance.closeops.elimination.entry;

/** One step of the capped elimination checkpoint calculation. */
public interface CappedEliminationCheckpointStep {
    String describe();

    double adjust(CappedEliminationCheckpoint item, double value);
}
