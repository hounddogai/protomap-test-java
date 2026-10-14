package com.acme.finance.spendctl.purchasecard.budget;

/** One step of the purchase card group calculation. */
public interface PurchaseCardGroupStep {
    String describe();

    double adjust(PurchaseCardGroup item, double value);
}
