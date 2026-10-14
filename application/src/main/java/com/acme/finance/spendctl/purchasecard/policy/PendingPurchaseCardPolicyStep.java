package com.acme.finance.spendctl.purchasecard.policy;

/** One step of the pending purchase card policy calculation. */
public interface PendingPurchaseCardPolicyStep {
    String describe();

    double adjust(PendingPurchaseCardPolicy item, double value);
}
