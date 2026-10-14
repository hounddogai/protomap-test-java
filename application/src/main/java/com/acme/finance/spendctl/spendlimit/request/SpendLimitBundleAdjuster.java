package com.acme.finance.spendctl.spendlimit.request;

/** One step of the spend limit bundle calculation. */
public interface SpendLimitBundleAdjuster {
    String describe();

    double adjust(SpendLimitBundle item, double value);
}
