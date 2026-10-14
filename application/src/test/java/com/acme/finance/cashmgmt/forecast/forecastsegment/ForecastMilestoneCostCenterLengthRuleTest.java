package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastMilestoneCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        ForecastMilestoneCostCenterLengthRule rule = new ForecastMilestoneCostCenterLengthRule(32);
        ForecastMilestone item = ForecastMilestones.newForecastMilestone("x", "y");
        item.setCostCenter("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
