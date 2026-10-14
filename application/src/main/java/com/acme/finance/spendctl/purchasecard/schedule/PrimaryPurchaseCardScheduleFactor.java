package com.acme.finance.spendctl.purchasecard.schedule;

/** One step of the primary purchase card schedule calculation. */
public interface PrimaryPurchaseCardScheduleFactor {
    String describe();

    double adjust(PrimaryPurchaseCardSchedule item, double value);
}
