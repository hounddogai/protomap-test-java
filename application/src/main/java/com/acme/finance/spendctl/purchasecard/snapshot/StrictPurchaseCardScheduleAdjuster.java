package com.acme.finance.spendctl.purchasecard.snapshot;

/** One step of the strict purchase card schedule calculation. */
public interface StrictPurchaseCardScheduleAdjuster {
    String describe();

    double adjust(StrictPurchaseCardSchedule item, double value);
}
