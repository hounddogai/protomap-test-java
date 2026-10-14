package com.acme.finance.fpna.planversion.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionVarianceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PlanVersionVarianceCodeLengthRule rule = new PlanVersionVarianceCodeLengthRule(16);
        PlanVersionVariance item = PlanVersionVariances.newPlanVersionVariance("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
