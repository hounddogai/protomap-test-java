package com.acme.finance.spendctl.spendlimit.rule;

/** One step of the global spend limit request calculation. */
public interface GlobalSpendLimitRequestFactor {
    String describe();

    double adjust(GlobalSpendLimitRequest item, double value);
}
