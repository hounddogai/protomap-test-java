package com.acme.finance.cashmgmt.cashposition.segment;

/** One step of the scheduled cash position bundle calculation. */
public interface ScheduledCashPositionBundleStep {
    String describe();

    double adjust(ScheduledCashPositionBundle item, double value);
}
