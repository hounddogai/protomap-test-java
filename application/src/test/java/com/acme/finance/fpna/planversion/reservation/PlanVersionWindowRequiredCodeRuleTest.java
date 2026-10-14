package com.acme.finance.fpna.planversion.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionWindowRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PlanVersionWindowRequiredCodeRule rule = new PlanVersionWindowRequiredCodeRule("plan version window needs this field");
        PlanVersionWindow item = PlanVersionWindows.newPlanVersionWindow("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
