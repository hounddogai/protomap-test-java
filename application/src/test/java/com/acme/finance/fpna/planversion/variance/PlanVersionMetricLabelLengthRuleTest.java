package com.acme.finance.fpna.planversion.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionMetricLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PlanVersionMetricLabelLengthRule rule = new PlanVersionMetricLabelLengthRule(86400);
        PlanVersionMetric item = PlanVersionMetrics.newPlanVersionMetric("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
