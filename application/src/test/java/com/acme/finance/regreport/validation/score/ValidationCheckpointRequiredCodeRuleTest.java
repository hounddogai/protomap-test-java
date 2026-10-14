package com.acme.finance.regreport.validation.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationCheckpointRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ValidationCheckpointRequiredCodeRule rule = new ValidationCheckpointRequiredCodeRule("validation checkpoint needs a value");
        ValidationCheckpoint item = ValidationCheckpoints.newValidationCheckpoint("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
