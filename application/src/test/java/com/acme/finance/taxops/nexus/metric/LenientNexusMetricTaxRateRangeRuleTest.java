package com.acme.finance.taxops.nexus.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientNexusMetricTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        LenientNexusMetricTaxRateRangeRule rule = new LenientNexusMetricTaxRateRangeRule(9.2, 4393.6);
        LenientNexusMetric item = LenientNexusMetrics.newLenientNexusMetric("x", "y");
        item.setTaxRate(4395.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
