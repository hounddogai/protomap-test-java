package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionAllocationRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        PlanVersionAllocationRequiredSourceRule rule = new PlanVersionAllocationRequiredSourceRule("plan version allocation needs an entry");
        PlanVersionAllocation item = PlanVersionAllocations.newPlanVersionAllocation("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
