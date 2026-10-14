package com.acme.finance.spendctl.purchasecard.bundle;

/** One step of the purchase card checkpoint calculation. */
public interface PurchaseCardCheckpointStep {
    String describe();

    double adjust(PurchaseCardCheckpoint item, double value);
}
