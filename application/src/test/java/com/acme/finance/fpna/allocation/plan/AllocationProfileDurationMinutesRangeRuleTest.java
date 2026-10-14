package com.acme.finance.fpna.allocation.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationProfileDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        AllocationProfileDurationMinutesRangeRule rule = new AllocationProfileDurationMinutesRangeRule(80, 86400);
        AllocationProfile item = AllocationProfiles.newAllocationProfile("x", "y");
        item.setDurationMinutes(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
