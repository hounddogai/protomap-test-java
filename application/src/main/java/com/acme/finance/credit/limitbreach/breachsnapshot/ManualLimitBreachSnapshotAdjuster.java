package com.acme.finance.credit.limitbreach.breachsnapshot;

/** One step of the manual limit breach snapshot calculation. */
public interface ManualLimitBreachSnapshotAdjuster {
    String describe();

    double adjust(ManualLimitBreachSnapshot item, double value);
}
