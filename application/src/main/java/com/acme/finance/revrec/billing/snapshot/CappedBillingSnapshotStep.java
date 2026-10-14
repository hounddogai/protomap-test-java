package com.acme.finance.revrec.billing.snapshot;

/** One step of the capped billing snapshot calculation. */
public interface CappedBillingSnapshotStep {
    String describe();

    double adjust(CappedBillingSnapshot item, double value);
}
