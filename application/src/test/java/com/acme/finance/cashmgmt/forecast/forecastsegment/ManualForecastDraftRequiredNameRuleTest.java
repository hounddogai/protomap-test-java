package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualForecastDraftRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ManualForecastDraftRequiredNameRule rule = new ManualForecastDraftRequiredNameRule("manual forecast draft needs this field");
        ManualForecastDraft item = ManualForecastDrafts.newManualForecastDraft("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
