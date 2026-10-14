package com.acme.finance.leasing.rightofuse.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WeightedRightOfUseMetricRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        WeightedRightOfUseMetricRequiredSegmentRule rule = new WeightedRightOfUseMetricRequiredSegmentRule("weighted right of use metric needs a value");
        WeightedRightOfUseMetric item = WeightedRightOfUseMetrics.newWeightedRightOfUseMetric("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
