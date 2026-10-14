package com.acme.finance.cashmgmt.forecast.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastRequestCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        ForecastRequestCostRangeRule rule = new ForecastRequestCostRangeRule(9.9, 3922.6);
        ForecastRequest item = ForecastRequests.newForecastRequest("x", "y");
        item.setCost(3924.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
