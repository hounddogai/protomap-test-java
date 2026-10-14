package com.acme.finance.cashmgmt.cashposition.metric;

/** One step of the cash position snapshot calculation. */
public interface CashPositionSnapshotStep {
    String describe();

    double adjust(CashPositionSnapshot item, double value);
}
