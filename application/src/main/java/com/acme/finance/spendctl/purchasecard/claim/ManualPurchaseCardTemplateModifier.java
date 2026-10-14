package com.acme.finance.spendctl.purchasecard.claim;

/** One step of the manual purchase card template calculation. */
public interface ManualPurchaseCardTemplateModifier {
    String describe();

    double adjust(ManualPurchaseCardTemplate item, double value);
}
