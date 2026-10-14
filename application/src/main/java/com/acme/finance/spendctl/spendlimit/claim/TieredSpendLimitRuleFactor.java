package com.acme.finance.spendctl.spendlimit.claim;

/** One step of the tiered spend limit rule calculation. */
public interface TieredSpendLimitRuleFactor {
    String describe();

    double adjust(TieredSpendLimitRule item, double value);
}
