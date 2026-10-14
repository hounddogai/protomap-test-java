package com.acme.finance.credit.limitbreach.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachRuleChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        LimitBreachRuleChecksumLengthRule rule = new LimitBreachRuleChecksumLengthRule(120);
        LimitBreachRule item = LimitBreachRules.newLimitBreachRule("x", "y");
        item.setChecksum("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
