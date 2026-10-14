package com.acme.finance.fpna.allocation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationPlanTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AllocationPlanTitleLengthRule rule = new AllocationPlanTitleLengthRule(80);
        AllocationPlan item = AllocationPlans.newAllocationPlan("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
