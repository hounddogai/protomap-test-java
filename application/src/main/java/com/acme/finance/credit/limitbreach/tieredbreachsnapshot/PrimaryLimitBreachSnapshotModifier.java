package com.acme.finance.credit.limitbreach.tieredbreachsnapshot;

/** One step of the primary limit breach snapshot calculation. */
public interface PrimaryLimitBreachSnapshotModifier {
    String describe();

    double adjust(PrimaryLimitBreachSnapshot item, double value);
}
