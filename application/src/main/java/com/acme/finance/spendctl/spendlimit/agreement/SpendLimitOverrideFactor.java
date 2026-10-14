package com.acme.finance.spendctl.spendlimit.agreement;

/** One step of the spend limit override calculation. */
public interface SpendLimitOverrideFactor {
    String describe();

    double adjust(SpendLimitOverride item, double value);
}
