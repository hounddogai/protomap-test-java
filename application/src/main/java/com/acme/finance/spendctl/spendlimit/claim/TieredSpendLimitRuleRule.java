package com.acme.finance.spendctl.spendlimit.claim;

import java.util.List;

/** A rule a tiered spend limit rule must pass. Check returns its problems, or none. */
public interface TieredSpendLimitRuleRule {
    List<String> check(TieredSpendLimitRule item);
}
