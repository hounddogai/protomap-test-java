package com.acme.finance.spendctl.spendlimit.target;

/** One step of the spend limit target calculation. */
public interface SpendLimitTargetModifier {
    String describe();

    double adjust(SpendLimitTarget item, double value);
}
