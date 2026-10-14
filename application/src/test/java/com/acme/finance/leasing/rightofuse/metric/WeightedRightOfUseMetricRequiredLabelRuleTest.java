package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedRightOfUseMetricRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        WeightedRightOfUseMetricRequiredLabelRule rule = new WeightedRightOfUseMetricRequiredLabelRule("weighted right of use metric needs this field");
        WeightedRightOfUseMetric item = WeightedRightOfUseMetrics.newWeightedRightOfUseMetric("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
