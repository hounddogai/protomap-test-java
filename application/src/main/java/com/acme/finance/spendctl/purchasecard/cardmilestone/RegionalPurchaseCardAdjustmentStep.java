package com.acme.finance.spendctl.purchasecard.cardmilestone;

/** One step of the regional purchase card adjustment calculation. */
public interface RegionalPurchaseCardAdjustmentStep {
    String describe();

    double adjust(RegionalPurchaseCardAdjustment item, double value);
}
