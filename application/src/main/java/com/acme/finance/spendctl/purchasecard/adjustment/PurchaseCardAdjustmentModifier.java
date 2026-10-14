package com.acme.finance.spendctl.purchasecard.adjustment;

/** One step of the purchase card adjustment calculation. */
public interface PurchaseCardAdjustmentModifier {
    String describe();

    double adjust(PurchaseCardAdjustment item, double value);
}
