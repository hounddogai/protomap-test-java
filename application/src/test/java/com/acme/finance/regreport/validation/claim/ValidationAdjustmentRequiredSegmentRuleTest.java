package com.acme.finance.regreport.validation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationAdjustmentRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        ValidationAdjustmentRequiredSegmentRule rule = new ValidationAdjustmentRequiredSegmentRule("validation adjustment needs a value");
        ValidationAdjustment item = ValidationAdjustments.newValidationAdjustment("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
