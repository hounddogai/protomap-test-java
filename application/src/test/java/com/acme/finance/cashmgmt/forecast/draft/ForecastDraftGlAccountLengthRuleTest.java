package com.acme.finance.cashmgmt.forecast.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastDraftGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        ForecastDraftGlAccountLengthRule rule = new ForecastDraftGlAccountLengthRule(1000);
        ForecastDraft item = ForecastDrafts.newForecastDraft("x", "y");
        item.setGlAccount("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
