package com.acme.finance.spendctl.spendlimit.rule;

/** One step of the spend limit rule calculation. */
public interface SpendLimitRuleModifier {
    String describe();

    double adjust(SpendLimitRule item, double value);
}
