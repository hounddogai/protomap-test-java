package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledForecastDraftRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ScheduledForecastDraftRequiredNameRule rule = new ScheduledForecastDraftRequiredNameRule("scheduled forecast draft needs a value");
        ScheduledForecastDraft item = ScheduledForecastDrafts.newScheduledForecastDraft("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
