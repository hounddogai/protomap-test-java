package com.acme.finance.cashmgmt.forecast.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastDraftRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ForecastDraftRequiredLabelRule rule = new ForecastDraftRequiredLabelRule("forecast draft needs a value");
        ForecastDraft item = ForecastDrafts.newForecastDraft("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
