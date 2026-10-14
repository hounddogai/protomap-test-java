package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledForecastDraftRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        ScheduledForecastDraftRequiredSegmentRule rule = new ScheduledForecastDraftRequiredSegmentRule("scheduled forecast draft needs an entry");
        ScheduledForecastDraft item = ScheduledForecastDrafts.newScheduledForecastDraft("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
