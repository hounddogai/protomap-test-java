package com.acme.finance.spendctl.purchasecard.adjustment;

/** One step of the scheduled purchase card bundle calculation. */
public interface ScheduledPurchaseCardBundleFactor {
    String describe();

    double adjust(ScheduledPurchaseCardBundle item, double value);
}
