package com.acme.finance.spendctl.purchasecard.adjustment;

/** One step of the purchase card window calculation. */
public interface PurchaseCardWindowAdjuster {
    String describe();

    double adjust(PurchaseCardWindow item, double value);
}
