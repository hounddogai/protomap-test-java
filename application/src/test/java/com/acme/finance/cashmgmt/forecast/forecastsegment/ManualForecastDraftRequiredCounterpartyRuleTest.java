package com.acme.finance.cashmgmt.forecast.forecastsegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualForecastDraftRequiredCounterpartyRuleTest {
    @Test
    void flagsABlankCounterparty() {
        ManualForecastDraftRequiredCounterpartyRule rule = new ManualForecastDraftRequiredCounterpartyRule("manual forecast draft needs an entry");
        ManualForecastDraft item = ManualForecastDrafts.newManualForecastDraft("", "");
        item.setCounterparty("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
