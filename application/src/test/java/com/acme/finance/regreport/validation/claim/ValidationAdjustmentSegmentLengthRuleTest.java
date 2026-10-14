package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationAdjustmentSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        ValidationAdjustmentSegmentLengthRule rule = new ValidationAdjustmentSegmentLengthRule(80);
        ValidationAdjustment item = ValidationAdjustments.newValidationAdjustment("x", "y");
        item.setSegment("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
