package com.acme.finance.taxops.taxlot.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotMetricSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        TaxLotMetricSegmentLengthRule rule = new TaxLotMetricSegmentLengthRule(16);
        TaxLotMetric item = TaxLotMetrics.newTaxLotMetric("x", "y");
        item.setSegment("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
