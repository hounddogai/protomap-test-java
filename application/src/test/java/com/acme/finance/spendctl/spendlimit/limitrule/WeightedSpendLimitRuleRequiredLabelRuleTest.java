package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedSpendLimitRuleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        WeightedSpendLimitRuleRequiredLabelRule rule = new WeightedSpendLimitRuleRequiredLabelRule("weighted spend limit rule needs an entry");
        WeightedSpendLimitRule item = WeightedSpendLimitRules.newWeightedSpendLimitRule("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
