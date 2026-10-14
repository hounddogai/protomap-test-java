package com.acme.finance.spendctl.purchasecard.cardmilestone;

/** One step of the adaptive purchase card bundle calculation. */
public interface AdaptivePurchaseCardBundleFactor {
    String describe();

    double adjust(AdaptivePurchaseCardBundle item, double value);
}
