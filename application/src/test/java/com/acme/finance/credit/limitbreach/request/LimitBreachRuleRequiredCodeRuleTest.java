package com.acme.finance.credit.limitbreach.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachRuleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LimitBreachRuleRequiredCodeRule rule = new LimitBreachRuleRequiredCodeRule("limit breach rule needs an entry");
        LimitBreachRule item = LimitBreachRules.newLimitBreachRule("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
