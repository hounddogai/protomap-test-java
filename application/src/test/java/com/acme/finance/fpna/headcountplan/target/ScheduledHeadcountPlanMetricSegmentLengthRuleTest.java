package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledHeadcountPlanMetricSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        ScheduledHeadcountPlanMetricSegmentLengthRule rule = new ScheduledHeadcountPlanMetricSegmentLengthRule(120);
        ScheduledHeadcountPlanMetric item = ScheduledHeadcountPlanMetrics.newScheduledHeadcountPlanMetric("x", "y");
        item.setSegment("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
