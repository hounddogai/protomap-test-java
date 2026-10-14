package com.acme.finance.spendctl.purchasecard.score;

/** One step of the purchase card score calculation. */
public interface PurchaseCardScoreAdjuster {
    String describe();

    double adjust(PurchaseCardScore item, double value);
}
