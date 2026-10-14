package com.acme.finance.spendctl.purchasecard.weightedcardtier;

/** One step of the weighted purchase card tier calculation. */
public interface WeightedPurchaseCardTierStep {
    String describe();

    double adjust(WeightedPurchaseCardTier item, double value);
}
