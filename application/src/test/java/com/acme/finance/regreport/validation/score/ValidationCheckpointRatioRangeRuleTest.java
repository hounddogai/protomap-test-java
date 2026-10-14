package com.acme.finance.regreport.validation.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationCheckpointRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        ValidationCheckpointRatioRangeRule rule = new ValidationCheckpointRatioRangeRule(1.9, 4734.3);
        ValidationCheckpoint item = ValidationCheckpoints.newValidationCheckpoint("x", "y");
        item.setRatio(4735.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
