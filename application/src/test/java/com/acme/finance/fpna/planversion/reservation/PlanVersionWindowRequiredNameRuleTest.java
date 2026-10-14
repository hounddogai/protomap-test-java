package com.acme.finance.fpna.planversion.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionWindowRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PlanVersionWindowRequiredNameRule rule = new PlanVersionWindowRequiredNameRule("plan version window needs this field");
        PlanVersionWindow item = PlanVersionWindows.newPlanVersionWindow("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
