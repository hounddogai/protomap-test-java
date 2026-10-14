package com.acme.finance.cashmgmt.forecast.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedForecastCheckpointRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        WeightedForecastCheckpointRequiredLabelRule rule = new WeightedForecastCheckpointRequiredLabelRule("weighted forecast checkpoint needs a value");
        WeightedForecastCheckpoint item = WeightedForecastCheckpoints.newWeightedForecastCheckpoint("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
