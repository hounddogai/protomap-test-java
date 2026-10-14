package com.acme.finance.fpna.planversion.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionMetricRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        PlanVersionMetricRequiredRegionRule rule = new PlanVersionMetricRequiredRegionRule("plan version metric needs this field");
        PlanVersionMetric item = PlanVersionMetrics.newPlanVersionMetric("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
