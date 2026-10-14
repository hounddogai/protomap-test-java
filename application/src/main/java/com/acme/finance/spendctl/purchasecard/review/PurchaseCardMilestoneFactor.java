package com.acme.finance.spendctl.purchasecard.review;

/** One step of the purchase card milestone calculation. */
public interface PurchaseCardMilestoneFactor {
    String describe();

    double adjust(PurchaseCardMilestone item, double value);
}
