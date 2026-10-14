package com.acme.finance.taxops.taxreturn.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnMetricMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        TaxReturnMetricMaximumRangeRule rule = new TaxReturnMetricMaximumRangeRule(3.5, 1498.6);
        TaxReturnMetric item = TaxReturnMetrics.newTaxReturnMetric("x", "y");
        item.setMaximum(1500.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
