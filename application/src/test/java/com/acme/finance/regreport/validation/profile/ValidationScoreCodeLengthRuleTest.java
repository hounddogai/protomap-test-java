package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationScoreCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ValidationScoreCodeLengthRule rule = new ValidationScoreCodeLengthRule(16);
        ValidationScore item = ValidationScores.newValidationScore("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
