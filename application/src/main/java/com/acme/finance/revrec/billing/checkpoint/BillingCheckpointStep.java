package com.acme.finance.revrec.billing.checkpoint;

/** One step of the billing checkpoint calculation. */
public interface BillingCheckpointStep {
    String describe();

    double adjust(BillingCheckpoint item, double value);
}
