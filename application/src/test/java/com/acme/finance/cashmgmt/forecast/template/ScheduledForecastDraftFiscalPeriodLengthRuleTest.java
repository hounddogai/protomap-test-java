package com.acme.finance.cashmgmt.forecast.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledForecastDraftFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        ScheduledForecastDraftFiscalPeriodLengthRule rule = new ScheduledForecastDraftFiscalPeriodLengthRule(16);
        ScheduledForecastDraft item = ScheduledForecastDrafts.newScheduledForecastDraft("x", "y");
        item.setFiscalPeriod("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
