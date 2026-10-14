package com.acme.finance.spendctl.purchasecard.profile;

/** One step of the primary purchase card snapshot calculation. */
public interface PrimaryPurchaseCardSnapshotFactor {
    String describe();

    double adjust(PrimaryPurchaseCardSnapshot item, double value);
}
