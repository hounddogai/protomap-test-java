package com.acme.finance.cashmgmt.forecast.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastGroupRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        ForecastGroupRevisionRangeRule rule = new ForecastGroupRevisionRangeRule(120, 86400);
        ForecastGroup item = ForecastGroups.newForecastGroup("x", "y");
        item.setRevision(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
