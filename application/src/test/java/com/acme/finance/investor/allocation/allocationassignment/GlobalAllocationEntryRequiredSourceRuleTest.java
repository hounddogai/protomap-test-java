package com.acme.finance.investor.allocation.allocationassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalAllocationEntryRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        GlobalAllocationEntryRequiredSourceRule rule = new GlobalAllocationEntryRequiredSourceRule("global allocation entry needs this field");
        GlobalAllocationEntry item = GlobalAllocationEntries.newGlobalAllocationEntry("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
