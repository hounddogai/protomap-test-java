package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPlanVersionRequestTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ScheduledPlanVersionRequestTitleLengthRule rule = new ScheduledPlanVersionRequestTitleLengthRule(32);
        ScheduledPlanVersionRequest item = ScheduledPlanVersionRequests.newScheduledPlanVersionRequest("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
