package com.acme.finance.closeops.reconciliation.checkpoint;

/** One step of the seasonal reconciliation checkpoint calculation. */
public interface SeasonalReconciliationCheckpointStep {
    String describe();

    double adjust(SeasonalReconciliationCheckpoint item, double value);
}
