package com.acme.finance.spendctl.purchasecard.quota;

/** One step of the purchase card record calculation. */
public interface PurchaseCardRecordStep {
    String describe();

    double adjust(PurchaseCardRecord item, double value);
}
