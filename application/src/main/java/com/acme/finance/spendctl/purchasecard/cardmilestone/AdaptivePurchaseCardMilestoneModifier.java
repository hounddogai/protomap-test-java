package com.acme.finance.spendctl.purchasecard.cardmilestone;

/** One step of the adaptive purchase card milestone calculation. */
public interface AdaptivePurchaseCardMilestoneModifier {
    String describe();

    double adjust(AdaptivePurchaseCardMilestone item, double value);
}
