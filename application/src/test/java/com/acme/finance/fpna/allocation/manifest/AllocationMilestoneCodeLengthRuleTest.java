package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationMilestoneCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AllocationMilestoneCodeLengthRule rule = new AllocationMilestoneCodeLengthRule(80);
        AllocationMilestone item = AllocationMilestones.newAllocationMilestone("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
