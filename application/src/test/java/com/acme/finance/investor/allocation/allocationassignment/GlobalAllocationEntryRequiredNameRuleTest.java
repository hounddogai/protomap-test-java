package com.acme.finance.investor.allocation.allocationassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalAllocationEntryRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        GlobalAllocationEntryRequiredNameRule rule = new GlobalAllocationEntryRequiredNameRule("global allocation entry needs an entry");
        GlobalAllocationEntry item = GlobalAllocationEntries.newGlobalAllocationEntry("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
