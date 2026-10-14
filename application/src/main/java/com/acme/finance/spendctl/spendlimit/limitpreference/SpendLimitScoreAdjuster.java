package com.acme.finance.spendctl.spendlimit.limitpreference;

/** One step of the spend limit score calculation. */
public interface SpendLimitScoreAdjuster {
    String describe();

    double adjust(SpendLimitScore item, double value);
}
