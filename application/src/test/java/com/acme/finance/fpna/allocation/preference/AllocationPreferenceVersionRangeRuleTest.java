package com.acme.finance.fpna.allocation.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationPreferenceVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        AllocationPreferenceVersionRangeRule rule = new AllocationPreferenceVersionRangeRule(16, 120);
        AllocationPreference item = AllocationPreferences.newAllocationPreference("x", "y");
        item.setVersion(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
