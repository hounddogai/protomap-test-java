package com.acme.finance.revrec.billing.snapshot;

/** One step of the scheduled billing checkpoint calculation. */
public interface ScheduledBillingCheckpointAdjuster {
    String describe();

    double adjust(ScheduledBillingCheckpoint item, double value);
}
