package com.acme.finance.regreport.validation.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationCheckpointBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        ValidationCheckpointBudgetRangeRule rule = new ValidationCheckpointBudgetRangeRule(7.3, 197.9);
        ValidationCheckpoint item = ValidationCheckpoints.newValidationCheckpoint("x", "y");
        item.setBudget(199.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
