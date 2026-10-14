package com.acme.finance.credit.limitbreach.snapshot;

/** One step of the limit breach snapshot calculation. */
public interface LimitBreachSnapshotFactor {
    String describe();

    double adjust(LimitBreachSnapshot item, double value);
}
