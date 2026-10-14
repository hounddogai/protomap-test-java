package com.acme.finance.cashmgmt.forecast.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedForecastCheckpointRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        WeightedForecastCheckpointRequiredPhoneRule rule = new WeightedForecastCheckpointRequiredPhoneRule("weighted forecast checkpoint needs a value");
        WeightedForecastCheckpoint item = WeightedForecastCheckpoints.newWeightedForecastCheckpoint("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
