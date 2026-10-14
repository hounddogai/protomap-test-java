package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PlanVersionAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PlanVersionAllocationCodeLengthRule rule = new PlanVersionAllocationCodeLengthRule(1000);
        PlanVersionAllocation item = PlanVersionAllocations.newPlanVersionAllocation("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
