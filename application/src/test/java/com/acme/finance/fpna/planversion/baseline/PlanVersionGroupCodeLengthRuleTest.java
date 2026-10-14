package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionGroupCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PlanVersionGroupCodeLengthRule rule = new PlanVersionGroupCodeLengthRule(16);
        PlanVersionGroup item = PlanVersionGroups.newPlanVersionGroup("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
