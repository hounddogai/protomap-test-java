package com.acme.finance.spendctl.purchasecard.budget;

/** One step of the purchase card request calculation. */
public interface PurchaseCardRequestAdjuster {
    String describe();

    double adjust(PurchaseCardRequest item, double value);
}
