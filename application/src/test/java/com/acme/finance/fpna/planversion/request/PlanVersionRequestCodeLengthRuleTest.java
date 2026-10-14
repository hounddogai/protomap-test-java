package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionRequestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PlanVersionRequestCodeLengthRule rule = new PlanVersionRequestCodeLengthRule(80);
        PlanVersionRequest item = PlanVersionRequests.newPlanVersionRequest("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
