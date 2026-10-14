package com.acme.finance.regreport.validation.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationTargetLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ValidationTargetLabelLengthRule rule = new ValidationTargetLabelLengthRule(3600);
        ValidationTarget item = ValidationTargets.newValidationTarget("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
