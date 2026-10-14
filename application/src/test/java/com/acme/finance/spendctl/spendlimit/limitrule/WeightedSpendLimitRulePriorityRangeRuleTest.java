package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedSpendLimitRulePriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        WeightedSpendLimitRulePriorityRangeRule rule = new WeightedSpendLimitRulePriorityRangeRule(80, 86400);
        WeightedSpendLimitRule item = WeightedSpendLimitRules.newWeightedSpendLimitRule("x", "y");
        item.setPriority(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
