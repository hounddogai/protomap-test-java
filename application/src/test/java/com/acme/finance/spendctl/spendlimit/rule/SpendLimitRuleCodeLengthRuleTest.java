package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitRuleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SpendLimitRuleCodeLengthRule rule = new SpendLimitRuleCodeLengthRule(255);
        SpendLimitRule item = SpendLimitRules.newSpendLimitRule("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
