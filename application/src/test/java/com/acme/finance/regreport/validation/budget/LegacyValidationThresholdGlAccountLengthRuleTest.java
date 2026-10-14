package com.acme.finance.regreport.validation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyValidationThresholdGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        LegacyValidationThresholdGlAccountLengthRule rule = new LegacyValidationThresholdGlAccountLengthRule(1000);
        LegacyValidationThreshold item = LegacyValidationThresholds.newLegacyValidationThreshold("x", "y");
        item.setGlAccount("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
