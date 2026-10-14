package com.acme.finance.revrec.billing.digest;

/** One step of the billing snapshot calculation. */
public interface BillingSnapshotStep {
    String describe();

    double adjust(BillingSnapshot item, double value);
}
