package com.acme.finance.fpna.planversion.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionRequestRequiredPhoneRuleTest {
    @Test
    void flagsABlankPhone() {
        PlanVersionRequestRequiredPhoneRule rule = new PlanVersionRequestRequiredPhoneRule("plan version request needs a value");
        PlanVersionRequest item = PlanVersionRequests.newPlanVersionRequest("", "");
        item.setPhone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
