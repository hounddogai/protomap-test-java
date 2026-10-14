package com.acme.finance.cashmgmt.forecast.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictForecastDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictForecastDraftRequiredCodeRule rule = new StrictForecastDraftRequiredCodeRule("strict forecast draft needs this field");
        StrictForecastDraft item = StrictForecastDrafts.newStrictForecastDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
