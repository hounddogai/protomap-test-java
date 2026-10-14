package com.acme.finance.taxops.taxlot.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TaxLotMetricRequiredCodeRule rule = new TaxLotMetricRequiredCodeRule("tax lot metric needs an entry");
        TaxLotMetric item = TaxLotMetrics.newTaxLotMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
