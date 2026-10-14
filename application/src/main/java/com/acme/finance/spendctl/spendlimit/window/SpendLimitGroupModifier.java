package com.acme.finance.spendctl.spendlimit.window;

/** One step of the spend limit group calculation. */
public interface SpendLimitGroupModifier {
    String describe();

    double adjust(SpendLimitGroup item, double value);
}
