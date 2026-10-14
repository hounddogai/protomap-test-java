package com.acme.finance.fpna.allocation.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationPreferenceRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        AllocationPreferenceRatioRangeRule rule = new AllocationPreferenceRatioRangeRule(4.1, 682.6);
        AllocationPreference item = AllocationPreferences.newAllocationPreference("x", "y");
        item.setRatio(684.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
