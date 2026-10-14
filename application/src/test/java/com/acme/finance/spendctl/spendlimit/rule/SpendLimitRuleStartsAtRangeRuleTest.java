package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitRuleStartsAtRangeRuleTest {
    @Test
    void flagsValuesAboveStartsAt() {
        SpendLimitRuleStartsAtRangeRule rule = new SpendLimitRuleStartsAtRangeRule(64, 255);
        SpendLimitRule item = SpendLimitRules.newSpendLimitRule("x", "y");
        item.setStartsAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
