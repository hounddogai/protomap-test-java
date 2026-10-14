package com.acme.finance.credit.limitbreach.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachRequestLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LimitBreachRequestLabelLengthRule rule = new LimitBreachRequestLabelLengthRule(32);
        LimitBreachRequest item = LimitBreachRequests.newLimitBreachRequest("x", "y");
        item.setLabel("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
