package com.acme.finance.taxops.nexus.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientNexusMetricWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        LenientNexusMetricWeightRangeRule rule = new LenientNexusMetricWeightRangeRule(4.9, 2324.0);
        LenientNexusMetric item = LenientNexusMetrics.newLenientNexusMetric("x", "y");
        item.setWeight(2325.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
