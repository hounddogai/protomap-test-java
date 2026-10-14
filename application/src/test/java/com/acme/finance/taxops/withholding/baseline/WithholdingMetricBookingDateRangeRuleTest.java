package com.acme.finance.taxops.withholding.baseline;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WithholdingMetricBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        WithholdingMetricBookingDateRangeRule rule = new WithholdingMetricBookingDateRangeRule(32, 255);
        WithholdingMetric item = WithholdingMetrics.newWithholdingMetric("x", "y");
        item.setBookingDate(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
