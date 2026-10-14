package com.acme.finance.regreport.validation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyValidationThresholdRequiredGlAccountRuleTest {
    @Test
    void flagsABlankGlAccount() {
        LegacyValidationThresholdRequiredGlAccountRule rule = new LegacyValidationThresholdRequiredGlAccountRule("legacy validation threshold needs an entry");
        LegacyValidationThreshold item = LegacyValidationThresholds.newLegacyValidationThreshold("", "");
        item.setGlAccount("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
