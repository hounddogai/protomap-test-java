package com.acme.finance.spendctl.spendlimit.limitrule;

/** One step of the legacy spend limit window calculation. */
public interface LegacySpendLimitWindowFactor {
    String describe();

    double adjust(LegacySpendLimitWindow item, double value);
}
