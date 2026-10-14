package com.acme.finance.credit.limitbreach.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachAssignmentCurrencyLengthRuleTest {
    @Test
    void flagsALongCurrency() {
        LimitBreachAssignmentCurrencyLengthRule rule = new LimitBreachAssignmentCurrencyLengthRule(120);
        LimitBreachAssignment item = LimitBreachAssignments.newLimitBreachAssignment("x", "y");
        item.setCurrency("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCurrency("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
