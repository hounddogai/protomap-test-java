package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedSpendLimitRuleCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        WeightedSpendLimitRuleCountryLengthRule rule = new WeightedSpendLimitRuleCountryLengthRule(120);
        WeightedSpendLimitRule item = WeightedSpendLimitRules.newWeightedSpendLimitRule("x", "y");
        item.setCountry("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
