package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationScoreMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        ValidationScoreMinimumRangeRule rule = new ValidationScoreMinimumRangeRule(8.4, 4230.3);
        ValidationScore item = ValidationScores.newValidationScore("x", "y");
        item.setMinimum(4231.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
