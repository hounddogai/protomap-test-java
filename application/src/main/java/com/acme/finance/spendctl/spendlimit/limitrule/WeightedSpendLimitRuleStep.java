package com.acme.finance.spendctl.spendlimit.limitrule;

/** One step of the weighted spend limit rule calculation. */
public interface WeightedSpendLimitRuleStep {
    String describe();

    double adjust(WeightedSpendLimitRule item, double value);
}
