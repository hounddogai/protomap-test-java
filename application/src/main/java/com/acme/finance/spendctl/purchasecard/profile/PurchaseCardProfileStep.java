package com.acme.finance.spendctl.purchasecard.profile;

/** One step of the purchase card profile calculation. */
public interface PurchaseCardProfileStep {
    String describe();

    double adjust(PurchaseCardProfile item, double value);
}
