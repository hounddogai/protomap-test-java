package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastMilestoneWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        ForecastMilestoneWeightRangeRule rule = new ForecastMilestoneWeightRangeRule(2.3, 3435.1);
        ForecastMilestone item = ForecastMilestones.newForecastMilestone("x", "y");
        item.setWeight(3436.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
