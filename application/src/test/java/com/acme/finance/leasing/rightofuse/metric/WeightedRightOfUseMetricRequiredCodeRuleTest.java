package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedRightOfUseMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        WeightedRightOfUseMetricRequiredCodeRule rule = new WeightedRightOfUseMetricRequiredCodeRule("weighted right of use metric needs this field");
        WeightedRightOfUseMetric item = WeightedRightOfUseMetrics.newWeightedRightOfUseMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
