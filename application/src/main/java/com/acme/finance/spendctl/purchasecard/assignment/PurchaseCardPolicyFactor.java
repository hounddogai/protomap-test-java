package com.acme.finance.spendctl.purchasecard.assignment;

/** One step of the purchase card policy calculation. */
public interface PurchaseCardPolicyFactor {
    String describe();

    double adjust(PurchaseCardPolicy item, double value);
}
