package com.acme.finance.spendctl.purchasecard.weightedcardtier;

/** One step of the adaptive purchase card exception calculation. */
public interface AdaptivePurchaseCardExceptionAdjuster {
    String describe();

    double adjust(AdaptivePurchaseCardException item, double value);
}
