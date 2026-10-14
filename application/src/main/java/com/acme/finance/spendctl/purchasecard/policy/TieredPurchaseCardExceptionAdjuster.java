package com.acme.finance.spendctl.purchasecard.policy;

/** One step of the tiered purchase card exception calculation. */
public interface TieredPurchaseCardExceptionAdjuster {
    String describe();

    double adjust(TieredPurchaseCardException item, double value);
}
