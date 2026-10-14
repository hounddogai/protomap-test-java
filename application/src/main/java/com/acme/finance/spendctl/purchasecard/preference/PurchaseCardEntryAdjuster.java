package com.acme.finance.spendctl.purchasecard.preference;

/** One step of the purchase card entry calculation. */
public interface PurchaseCardEntryAdjuster {
    String describe();

    double adjust(PurchaseCardEntry item, double value);
}
