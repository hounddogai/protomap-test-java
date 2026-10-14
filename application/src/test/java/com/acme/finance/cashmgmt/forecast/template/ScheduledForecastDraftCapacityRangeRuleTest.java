package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledForecastDraftCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        ScheduledForecastDraftCapacityRangeRule rule = new ScheduledForecastDraftCapacityRangeRule(1000, 86400);
        ScheduledForecastDraft item = ScheduledForecastDrafts.newScheduledForecastDraft("x", "y");
        item.setCapacity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
