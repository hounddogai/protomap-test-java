package com.acme.finance.investor.allocation.allocationassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalAllocationEntryAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        GlobalAllocationEntryAmountRangeRule rule = new GlobalAllocationEntryAmountRangeRule(9.5, 3170.5);
        GlobalAllocationEntry item = GlobalAllocationEntries.newGlobalAllocationEntry("x", "y");
        item.setAmount(3172.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
