package com.acme.finance.regreport.validation.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedValidationCheckpointFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        WeightedValidationCheckpointFxRateRangeRule rule = new WeightedValidationCheckpointFxRateRangeRule(5.2, 3348.6);
        WeightedValidationCheckpoint item = WeightedValidationCheckpoints.newWeightedValidationCheckpoint("x", "y");
        item.setFxRate(3350.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
