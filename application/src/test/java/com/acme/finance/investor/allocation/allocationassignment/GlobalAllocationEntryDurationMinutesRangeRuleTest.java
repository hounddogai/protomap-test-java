package com.acme.finance.investor.allocation.allocationassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalAllocationEntryDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        GlobalAllocationEntryDurationMinutesRangeRule rule = new GlobalAllocationEntryDurationMinutesRangeRule(32, 80);
        GlobalAllocationEntry item = GlobalAllocationEntries.newGlobalAllocationEntry("x", "y");
        item.setDurationMinutes(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
