package com.acme.finance.fpna.headcountplan.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledHeadcountPlanMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduledHeadcountPlanMetricRequiredCodeRule rule = new ScheduledHeadcountPlanMetricRequiredCodeRule("scheduled headcount plan metric needs a value");
        ScheduledHeadcountPlanMetric item = ScheduledHeadcountPlanMetrics.newScheduledHeadcountPlanMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
