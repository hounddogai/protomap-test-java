package com.acme.finance.taxops.taxlot.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotMetricRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        TaxLotMetricRequiredSegmentRule rule = new TaxLotMetricRequiredSegmentRule("tax lot metric needs a value");
        TaxLotMetric item = TaxLotMetrics.newTaxLotMetric("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
