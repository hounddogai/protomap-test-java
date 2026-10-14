package com.acme.finance.spendctl.purchasecard.preference;

/** One step of the default purchase card schedule calculation. */
public interface DefaultPurchaseCardScheduleAdjuster {
    String describe();

    double adjust(DefaultPurchaseCardSchedule item, double value);
}
