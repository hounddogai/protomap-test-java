package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionAllocationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PlanVersionAllocationRequiredCodeRule rule = new PlanVersionAllocationRequiredCodeRule("plan version allocation needs a value");
        PlanVersionAllocation item = PlanVersionAllocations.newPlanVersionAllocation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
