package com.acme.finance.fpna.allocation.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationPreferenceRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        AllocationPreferenceRequiredNameRule rule = new AllocationPreferenceRequiredNameRule("allocation preference needs a value");
        AllocationPreference item = AllocationPreferences.newAllocationPreference("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
