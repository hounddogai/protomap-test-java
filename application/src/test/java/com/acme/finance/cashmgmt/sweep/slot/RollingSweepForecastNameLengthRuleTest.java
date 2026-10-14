package com.acme.finance.cashmgmt.sweep.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingSweepForecastNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RollingSweepForecastNameLengthRule rule = new RollingSweepForecastNameLengthRule(1000);
        RollingSweepForecast item = RollingSweepForecasts.newRollingSweepForecast("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
