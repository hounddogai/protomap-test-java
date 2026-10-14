package com.acme.finance.fpna.allocation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationProfileTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        AllocationProfileTitleLengthRule rule = new AllocationProfileTitleLengthRule(1000);
        AllocationProfile item = AllocationProfiles.newAllocationProfile("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
