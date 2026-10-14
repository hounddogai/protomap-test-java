package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionAllocationMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        PlanVersionAllocationMarginRangeRule rule = new PlanVersionAllocationMarginRangeRule(1.4, 4845.4);
        PlanVersionAllocation item = PlanVersionAllocations.newPlanVersionAllocation("x", "y");
        item.setMargin(4846.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
