package com.acme.finance.investor.allocation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationProfileCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        AllocationProfileCeilingRangeRule rule = new AllocationProfileCeilingRangeRule(7.7, 4672.2);
        AllocationProfile item = AllocationProfiles.newAllocationProfile("x", "y");
        item.setCeiling(4673.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
