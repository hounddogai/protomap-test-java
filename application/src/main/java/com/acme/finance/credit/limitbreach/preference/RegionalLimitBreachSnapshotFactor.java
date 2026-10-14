package com.acme.finance.credit.limitbreach.preference;

/** One step of the regional limit breach snapshot calculation. */
public interface RegionalLimitBreachSnapshotFactor {
    String describe();

    double adjust(RegionalLimitBreachSnapshot item, double value);
}
