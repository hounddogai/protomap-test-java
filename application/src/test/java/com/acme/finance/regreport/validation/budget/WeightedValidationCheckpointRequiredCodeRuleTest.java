package com.acme.finance.regreport.validation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedValidationCheckpointRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedValidationCheckpointRequiredCodeRule rule = new WeightedValidationCheckpointRequiredCodeRule("weighted validation checkpoint needs an entry");
        WeightedValidationCheckpoint item = WeightedValidationCheckpoints.newWeightedValidationCheckpoint("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
