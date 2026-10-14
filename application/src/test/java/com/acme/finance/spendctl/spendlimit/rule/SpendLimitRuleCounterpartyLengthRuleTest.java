package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitRuleCounterpartyLengthRuleTest {
    @Test
    void flagsALongCounterparty() {
        SpendLimitRuleCounterpartyLengthRule rule = new SpendLimitRuleCounterpartyLengthRule(16);
        SpendLimitRule item = SpendLimitRules.newSpendLimitRule("x", "y");
        item.setCounterparty("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCounterparty("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
