package com.acme.finance.fpna.planversion.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionWindowCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PlanVersionWindowCodeLengthRule rule = new PlanVersionWindowCodeLengthRule(1000);
        PlanVersionWindow item = PlanVersionWindows.newPlanVersionWindow("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
