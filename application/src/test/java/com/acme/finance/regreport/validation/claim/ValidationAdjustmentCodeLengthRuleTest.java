package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationAdjustmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ValidationAdjustmentCodeLengthRule rule = new ValidationAdjustmentCodeLengthRule(120);
        ValidationAdjustment item = ValidationAdjustments.newValidationAdjustment("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
