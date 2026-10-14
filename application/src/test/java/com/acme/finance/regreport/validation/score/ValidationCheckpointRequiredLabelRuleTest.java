package com.acme.finance.regreport.validation.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ValidationCheckpointRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ValidationCheckpointRequiredLabelRule rule = new ValidationCheckpointRequiredLabelRule("validation checkpoint needs an entry");
        ValidationCheckpoint item = ValidationCheckpoints.newValidationCheckpoint("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
