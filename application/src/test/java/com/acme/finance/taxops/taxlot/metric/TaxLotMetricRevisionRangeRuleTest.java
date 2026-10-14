package com.acme.finance.taxops.taxlot.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotMetricRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        TaxLotMetricRevisionRangeRule rule = new TaxLotMetricRevisionRangeRule(80, 120);
        TaxLotMetric item = TaxLotMetrics.newTaxLotMetric("x", "y");
        item.setRevision(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
