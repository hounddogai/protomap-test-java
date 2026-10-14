package com.acme.finance.credit.limitbreach.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LimitBreachAssignmentCodeLengthRule rule = new LimitBreachAssignmentCodeLengthRule(86400);
        LimitBreachAssignment item = LimitBreachAssignments.newLimitBreachAssignment("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
