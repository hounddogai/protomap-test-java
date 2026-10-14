package com.acme.finance.closeops.elimination.rule;

/** One step of the adaptive elimination checkpoint calculation. */
public interface AdaptiveEliminationCheckpointFactor {
    String describe();

    double adjust(AdaptiveEliminationCheckpoint item, double value);
}
