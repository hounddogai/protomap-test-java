package com.acme.finance.cashmgmt.sweep.sweepnotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimarySweepForecastCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        PrimarySweepForecastCapacityRangeRule rule = new PrimarySweepForecastCapacityRangeRule(16, 3600);
        PrimarySweepForecast item = PrimarySweepForecasts.newPrimarySweepForecast("x", "y");
        item.setCapacity(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
