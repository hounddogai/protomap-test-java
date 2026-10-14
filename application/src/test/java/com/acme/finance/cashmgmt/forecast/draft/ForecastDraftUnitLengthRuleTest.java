package com.acme.finance.cashmgmt.forecast.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastDraftUnitLengthRuleTest {
    @Test
    void flagsALongUnit() {
        ForecastDraftUnitLengthRule rule = new ForecastDraftUnitLengthRule(120);
        ForecastDraft item = ForecastDrafts.newForecastDraft("x", "y");
        item.setUnit("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setUnit("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
