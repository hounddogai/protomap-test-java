package com.acme.finance.regreport.validation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationRuleChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        ValidationRuleChecksumLengthRule rule = new ValidationRuleChecksumLengthRule(86400);
        ValidationRule item = ValidationRules.newValidationRule("x", "y");
        item.setChecksum("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
