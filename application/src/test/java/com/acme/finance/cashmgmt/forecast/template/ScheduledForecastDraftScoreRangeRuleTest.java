package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledForecastDraftScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        ScheduledForecastDraftScoreRangeRule rule = new ScheduledForecastDraftScoreRangeRule(7.0, 634.8);
        ScheduledForecastDraft item = ScheduledForecastDrafts.newScheduledForecastDraft("x", "y");
        item.setScore(636.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
