package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PlanVersionAllocationFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        PlanVersionAllocationFxRateRangeRule rule = new PlanVersionAllocationFxRateRangeRule(3.7, 902.6);
        PlanVersionAllocation item = PlanVersionAllocations.newPlanVersionAllocation("x", "y");
        item.setFxRate(904.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
