package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPlanVersionRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduledPlanVersionRequestRequiredCodeRule rule = new ScheduledPlanVersionRequestRequiredCodeRule("scheduled plan version request needs an entry");
        ScheduledPlanVersionRequest item = ScheduledPlanVersionRequests.newScheduledPlanVersionRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
