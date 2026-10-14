package com.acme.finance.closeops.elimination.policy;

/** One step of the elimination checkpoint calculation. */
public interface EliminationCheckpointAdjuster {
    String describe();

    double adjust(EliminationCheckpoint item, double value);
}
