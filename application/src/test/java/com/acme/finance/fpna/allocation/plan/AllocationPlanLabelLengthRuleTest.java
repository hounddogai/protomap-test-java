package com.acme.finance.fpna.allocation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationPlanLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AllocationPlanLabelLengthRule rule = new AllocationPlanLabelLengthRule(1000);
        AllocationPlan item = AllocationPlans.newAllocationPlan("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
