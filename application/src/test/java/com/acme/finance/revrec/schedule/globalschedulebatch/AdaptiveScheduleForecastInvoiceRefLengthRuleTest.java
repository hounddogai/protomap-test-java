package com.acme.finance.revrec.schedule.globalschedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveScheduleForecastInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        AdaptiveScheduleForecastInvoiceRefLengthRule rule = new AdaptiveScheduleForecastInvoiceRefLengthRule(1000);
        AdaptiveScheduleForecast item = AdaptiveScheduleForecasts.newAdaptiveScheduleForecast("x", "y");
        item.setInvoiceRef("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
