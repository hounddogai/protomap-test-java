package com.acme.finance.revrec.schedule.globalschedulebatch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveScheduleForecastRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        AdaptiveScheduleForecastRequiredInvoiceRefRule rule = new AdaptiveScheduleForecastRequiredInvoiceRefRule("adaptive schedule forecast needs a value");
        AdaptiveScheduleForecast item = AdaptiveScheduleForecasts.newAdaptiveScheduleForecast("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
