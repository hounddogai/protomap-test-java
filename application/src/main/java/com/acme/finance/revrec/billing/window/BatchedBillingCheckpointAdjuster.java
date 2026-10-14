package com.acme.finance.revrec.billing.window;

/** One step of the batched billing checkpoint calculation. */
public interface BatchedBillingCheckpointAdjuster {
    String describe();

    double adjust(BatchedBillingCheckpoint item, double value);
}
