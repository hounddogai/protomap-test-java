package com.acme.finance.cashmgmt.forecast.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalForecastMilestoneFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        RegionalForecastMilestoneFloorValueRangeRule rule = new RegionalForecastMilestoneFloorValueRangeRule(7.0, 1256.5);
        RegionalForecastMilestone item = RegionalForecastMilestones.newRegionalForecastMilestone("x", "y");
        item.setFloorValue(1258.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
