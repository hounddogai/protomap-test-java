package com.acme.finance.regreport.validation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationBundleSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        ValidationBundleSegmentLengthRule rule = new ValidationBundleSegmentLengthRule(16);
        ValidationBundle item = ValidationBundles.newValidationBundle("x", "y");
        item.setSegment("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
