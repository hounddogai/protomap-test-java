package com.acme.finance.spendctl.spendlimit.bundle;

/** One step of the spend limit snapshot calculation. */
public interface SpendLimitSnapshotAdjuster {
    String describe();

    double adjust(SpendLimitSnapshot item, double value);
}
