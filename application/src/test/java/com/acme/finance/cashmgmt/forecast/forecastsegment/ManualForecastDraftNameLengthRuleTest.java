package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualForecastDraftNameLengthRuleTest {
    @Test
    void flagsALongName() {
        ManualForecastDraftNameLengthRule rule = new ManualForecastDraftNameLengthRule(120);
        ManualForecastDraft item = ManualForecastDrafts.newManualForecastDraft("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
