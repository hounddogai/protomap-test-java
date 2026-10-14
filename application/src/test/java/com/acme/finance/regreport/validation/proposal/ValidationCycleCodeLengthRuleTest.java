package com.acme.finance.regreport.validation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationCycleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ValidationCycleCodeLengthRule rule = new ValidationCycleCodeLengthRule(86400);
        ValidationCycle item = ValidationCycles.newValidationCycle("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
