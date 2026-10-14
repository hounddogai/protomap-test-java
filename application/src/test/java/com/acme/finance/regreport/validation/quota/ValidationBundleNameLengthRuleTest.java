package com.acme.finance.regreport.validation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationBundleNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ValidationBundleNameLengthRule rule = new ValidationBundleNameLengthRule(86400);
        ValidationBundle item = ValidationBundles.newValidationBundle("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
