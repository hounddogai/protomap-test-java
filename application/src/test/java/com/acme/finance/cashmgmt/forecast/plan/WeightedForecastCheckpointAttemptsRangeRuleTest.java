package com.acme.finance.cashmgmt.forecast.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedForecastCheckpointAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        WeightedForecastCheckpointAttemptsRangeRule rule = new WeightedForecastCheckpointAttemptsRangeRule(255, 1000);
        WeightedForecastCheckpoint item = WeightedForecastCheckpoints.newWeightedForecastCheckpoint("x", "y");
        item.setAttempts(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
