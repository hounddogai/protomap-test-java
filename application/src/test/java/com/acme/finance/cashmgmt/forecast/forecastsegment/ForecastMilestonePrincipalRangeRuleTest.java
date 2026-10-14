package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastMilestonePrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        ForecastMilestonePrincipalRangeRule rule = new ForecastMilestonePrincipalRangeRule(1.2, 3580.2);
        ForecastMilestone item = ForecastMilestones.newForecastMilestone("x", "y");
        item.setPrincipal(3581.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
