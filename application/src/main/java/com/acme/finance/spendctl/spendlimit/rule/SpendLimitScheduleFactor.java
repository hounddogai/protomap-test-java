package com.acme.finance.spendctl.spendlimit.rule;

/** One step of the spend limit schedule calculation. */
public interface SpendLimitScheduleFactor {
    String describe();

    double adjust(SpendLimitSchedule item, double value);
}
