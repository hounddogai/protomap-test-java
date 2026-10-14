package com.acme.finance.spendctl.purchasecard.preference;

/** One step of the purchase card preference calculation. */
public interface PurchaseCardPreferenceStep {
    String describe();

    double adjust(PurchaseCardPreference item, double value);
}
