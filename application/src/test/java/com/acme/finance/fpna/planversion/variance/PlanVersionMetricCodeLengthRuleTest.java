package com.acme.finance.fpna.planversion.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PlanVersionMetricCodeLengthRule rule = new PlanVersionMetricCodeLengthRule(16);
        PlanVersionMetric item = PlanVersionMetrics.newPlanVersionMetric("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
