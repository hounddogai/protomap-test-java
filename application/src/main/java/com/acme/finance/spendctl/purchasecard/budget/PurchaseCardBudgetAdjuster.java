package com.acme.finance.spendctl.purchasecard.budget;

/** One step of the purchase card budget calculation. */
public interface PurchaseCardBudgetAdjuster {
    String describe();

    double adjust(PurchaseCardBudget item, double value);
}
