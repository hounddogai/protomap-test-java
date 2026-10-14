package com.acme.finance.fpna.planversion.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledPlanVersionRequestRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ScheduledPlanVersionRequestRequiredTitleRule rule = new ScheduledPlanVersionRequestRequiredTitleRule("scheduled plan version request needs an entry");
        ScheduledPlanVersionRequest item = ScheduledPlanVersionRequests.newScheduledPlanVersionRequest("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
