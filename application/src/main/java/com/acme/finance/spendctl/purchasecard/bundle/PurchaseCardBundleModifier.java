package com.acme.finance.spendctl.purchasecard.bundle;

/** One step of the purchase card bundle calculation. */
public interface PurchaseCardBundleModifier {
    String describe();

    double adjust(PurchaseCardBundle item, double value);
}
