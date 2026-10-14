package com.acme.finance.taxops.taxreturn.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnMetricQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        TaxReturnMetricQuantityRangeRule rule = new TaxReturnMetricQuantityRangeRule(32, 120);
        TaxReturnMetric item = TaxReturnMetrics.newTaxReturnMetric("x", "y");
        item.setQuantity(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
