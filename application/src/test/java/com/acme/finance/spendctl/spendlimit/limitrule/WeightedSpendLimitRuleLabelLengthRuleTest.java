package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedSpendLimitRuleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        WeightedSpendLimitRuleLabelLengthRule rule = new WeightedSpendLimitRuleLabelLengthRule(3600);
        WeightedSpendLimitRule item = WeightedSpendLimitRules.newWeightedSpendLimitRule("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
