package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationScoreLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ValidationScoreLabelLengthRule rule = new ValidationScoreLabelLengthRule(1000);
        ValidationScore item = ValidationScores.newValidationScore("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
