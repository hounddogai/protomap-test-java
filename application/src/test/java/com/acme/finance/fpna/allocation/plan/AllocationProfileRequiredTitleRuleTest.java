package com.acme.finance.fpna.allocation.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationProfileRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        AllocationProfileRequiredTitleRule rule = new AllocationProfileRequiredTitleRule("allocation profile needs a value");
        AllocationProfile item = AllocationProfiles.newAllocationProfile("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
