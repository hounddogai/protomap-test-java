package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationScoreThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        ValidationScoreThresholdRangeRule rule = new ValidationScoreThresholdRangeRule(2.3, 1995.9);
        ValidationScore item = ValidationScores.newValidationScore("x", "y");
        item.setThreshold(1997.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
