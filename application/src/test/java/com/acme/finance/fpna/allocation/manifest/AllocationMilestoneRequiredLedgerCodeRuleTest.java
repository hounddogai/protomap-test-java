package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationMilestoneRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        AllocationMilestoneRequiredLedgerCodeRule rule = new AllocationMilestoneRequiredLedgerCodeRule("allocation milestone needs this field");
        AllocationMilestone item = AllocationMilestones.newAllocationMilestone("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
