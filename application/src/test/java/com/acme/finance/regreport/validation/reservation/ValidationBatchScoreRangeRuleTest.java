package com.acme.finance.regreport.validation.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationBatchScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        ValidationBatchScoreRangeRule rule = new ValidationBatchScoreRangeRule(7.1, 4510.7);
        ValidationBatch item = ValidationBatches.newValidationBatch("x", "y");
        item.setScore(4512.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
