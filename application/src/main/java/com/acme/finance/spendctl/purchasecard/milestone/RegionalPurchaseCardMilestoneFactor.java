package com.acme.finance.spendctl.purchasecard.milestone;

/** One step of the regional purchase card milestone calculation. */
public interface RegionalPurchaseCardMilestoneFactor {
    String describe();

    double adjust(RegionalPurchaseCardMilestone item, double value);
}
