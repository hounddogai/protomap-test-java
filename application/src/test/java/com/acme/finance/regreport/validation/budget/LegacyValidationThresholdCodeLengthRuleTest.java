package com.acme.finance.regreport.validation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyValidationThresholdCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyValidationThresholdCodeLengthRule rule = new LegacyValidationThresholdCodeLengthRule(64);
        LegacyValidationThreshold item = LegacyValidationThresholds.newLegacyValidationThreshold("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
