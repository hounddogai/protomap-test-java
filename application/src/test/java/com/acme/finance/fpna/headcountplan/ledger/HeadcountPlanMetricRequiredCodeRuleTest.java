package com.acme.finance.fpna.headcountplan.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class HeadcountPlanMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        HeadcountPlanMetricRequiredCodeRule rule = new HeadcountPlanMetricRequiredCodeRule("headcount plan metric needs a value");
        HeadcountPlanMetric item = HeadcountPlanMetrics.newHeadcountPlanMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
