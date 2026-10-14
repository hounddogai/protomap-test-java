package com.acme.finance.regreport.validation.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationBatchCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ValidationBatchCodeLengthRule rule = new ValidationBatchCodeLengthRule(255);
        ValidationBatch item = ValidationBatches.newValidationBatch("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
