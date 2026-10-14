package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationProfileRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        ValidationProfileRatioRangeRule rule = new ValidationProfileRatioRangeRule(4.1, 1647.6);
        ValidationProfile item = ValidationProfiles.newValidationProfile("x", "y");
        item.setRatio(1649.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
