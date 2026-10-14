package com.acme.finance.spendctl.purchasecard.budget;

/** One step of the purchase card manifest calculation. */
public interface PurchaseCardManifestStep {
    String describe();

    double adjust(PurchaseCardManifest item, double value);
}
