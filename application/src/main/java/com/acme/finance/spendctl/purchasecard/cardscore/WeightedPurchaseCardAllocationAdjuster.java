package com.acme.finance.spendctl.purchasecard.cardscore;

/** One step of the weighted purchase card allocation calculation. */
public interface WeightedPurchaseCardAllocationAdjuster {
    String describe();

    double adjust(WeightedPurchaseCardAllocation item, double value);
}
