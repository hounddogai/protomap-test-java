package com.acme.finance.spendctl.spendlimit.window;

/** One step of the spend limit window calculation. */
public interface SpendLimitWindowAdjuster {
    String describe();

    double adjust(SpendLimitWindow item, double value);
}
