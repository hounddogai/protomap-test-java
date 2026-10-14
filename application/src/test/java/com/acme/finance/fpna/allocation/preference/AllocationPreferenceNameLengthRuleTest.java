package com.acme.finance.fpna.allocation.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationPreferenceNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AllocationPreferenceNameLengthRule rule = new AllocationPreferenceNameLengthRule(80);
        AllocationPreference item = AllocationPreferences.newAllocationPreference("x", "y");
        item.setName("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
