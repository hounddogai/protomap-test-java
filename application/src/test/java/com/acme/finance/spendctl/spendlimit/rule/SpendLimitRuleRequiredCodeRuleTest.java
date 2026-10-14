package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SpendLimitRuleRequiredCodeRule rule = new SpendLimitRuleRequiredCodeRule("spend limit rule needs an entry");
        SpendLimitRule item = SpendLimitRules.newSpendLimitRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
