package com.acme.finance.spendctl.purchasecard.claim;

/** One step of the manual purchase card checkpoint calculation. */
public interface ManualPurchaseCardCheckpointFactor {
    String describe();

    double adjust(ManualPurchaseCardCheckpoint item, double value);
}
