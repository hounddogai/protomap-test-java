package com.acme.finance.investor.allocation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationPreferenceCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        AllocationPreferenceCategoryLengthRule rule = new AllocationPreferenceCategoryLengthRule(255);
        AllocationPreference item = AllocationPreferences.newAllocationPreference("x", "y");
        item.setCategory("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
