package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitRuleRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        SpendLimitRuleRequiredPhoneRule rule = new SpendLimitRuleRequiredPhoneRule("spend limit rule needs an entry");
        SpendLimitRule item = SpendLimitRules.newSpendLimitRule("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
