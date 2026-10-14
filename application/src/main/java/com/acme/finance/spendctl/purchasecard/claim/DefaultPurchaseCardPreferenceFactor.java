package com.acme.finance.spendctl.purchasecard.claim;

/** One step of the default purchase card preference calculation. */
public interface DefaultPurchaseCardPreferenceFactor {
    String describe();

    double adjust(DefaultPurchaseCardPreference item, double value);
}
