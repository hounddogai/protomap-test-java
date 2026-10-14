package com.acme.finance.spendctl.purchasecard.tier;

/** One step of the purchase card exception calculation. */
public interface PurchaseCardExceptionFactor {
    String describe();

    double adjust(PurchaseCardException item, double value);
}
