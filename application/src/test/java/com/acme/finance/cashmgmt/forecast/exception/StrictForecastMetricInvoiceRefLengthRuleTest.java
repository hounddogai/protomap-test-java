package com.acme.finance.cashmgmt.forecast.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictForecastMetricInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        StrictForecastMetricInvoiceRefLengthRule rule = new StrictForecastMetricInvoiceRefLengthRule(255);
        StrictForecastMetric item = StrictForecastMetrics.newStrictForecastMetric("x", "y");
        item.setInvoiceRef("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
