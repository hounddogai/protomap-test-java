package com.acme.finance.closeops.consolidation.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledConsolidationAllocationOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        ScheduledConsolidationAllocationOwnerIdLengthRule rule = new ScheduledConsolidationAllocationOwnerIdLengthRule(16);
        ScheduledConsolidationAllocation item = ScheduledConsolidationAllocations.newScheduledConsolidationAllocation("x", "y");
        item.setOwnerId("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
