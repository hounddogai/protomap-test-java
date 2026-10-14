package com.acme.finance.fpna.allocation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationPlanRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AllocationPlanRequiredCodeRule rule = new AllocationPlanRequiredCodeRule("allocation plan needs this field");
        AllocationPlan item = AllocationPlans.newAllocationPlan("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
