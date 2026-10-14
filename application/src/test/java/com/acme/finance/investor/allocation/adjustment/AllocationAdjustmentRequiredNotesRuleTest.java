package com.acme.finance.investor.allocation.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationAdjustmentRequiredNotesRuleTest {
    @Test
    void flagsABlankNotes() {
        AllocationAdjustmentRequiredNotesRule rule = new AllocationAdjustmentRequiredNotesRule("allocation adjustment needs an entry");
        AllocationAdjustment item = AllocationAdjustments.newAllocationAdjustment("", "");
        item.setNotes("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
