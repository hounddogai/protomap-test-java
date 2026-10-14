package com.acme.finance.investor.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationProfileRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        AllocationProfileRateRangeRule rule = new AllocationProfileRateRangeRule(9.0, 1662.8);
        AllocationProfile item = AllocationProfiles.newAllocationProfile("x", "y");
        item.setRate(1664.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
