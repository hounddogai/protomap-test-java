package com.acme.finance.spendctl.purchasecard.assignment;

/** One step of the weighted purchase card record calculation. */
public interface WeightedPurchaseCardRecordModifier {
    String describe();

    double adjust(WeightedPurchaseCardRecord item, double value);
}
