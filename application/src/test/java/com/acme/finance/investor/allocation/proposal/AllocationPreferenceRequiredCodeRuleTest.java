package com.acme.finance.investor.allocation.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationPreferenceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AllocationPreferenceRequiredCodeRule rule = new AllocationPreferenceRequiredCodeRule("allocation preference needs a value");
        AllocationPreference item = AllocationPreferences.newAllocationPreference("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
