package com.acme.finance.spendctl.spendlimit.limitrule;

import java.util.List;

/** A rule a weighted spend limit rule must pass. Check returns its problems, or none. */
public interface WeightedSpendLimitRuleRule {
    List<String> check(WeightedSpendLimitRule item);
}
