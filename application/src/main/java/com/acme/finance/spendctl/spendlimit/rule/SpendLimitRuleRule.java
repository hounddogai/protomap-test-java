package com.acme.finance.spendctl.spendlimit.rule;

import java.util.List;

/** A rule a spend limit rule must pass. Check returns its problems, or none. */
public interface SpendLimitRuleRule {
    List<String> check(SpendLimitRule item);
}
