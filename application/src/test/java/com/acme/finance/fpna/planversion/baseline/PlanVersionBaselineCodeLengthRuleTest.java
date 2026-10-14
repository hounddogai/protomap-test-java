package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PlanVersionBaselineCodeLengthRule rule = new PlanVersionBaselineCodeLengthRule(32);
        PlanVersionBaseline item = PlanVersionBaselines.newPlanVersionBaseline("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
