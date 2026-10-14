package com.acme.finance.fpna.allocation.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryAllocationProfileGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        PrimaryAllocationProfileGraceDaysRangeRule rule = new PrimaryAllocationProfileGraceDaysRangeRule(3600, 3600);
        PrimaryAllocationProfile item = PrimaryAllocationProfiles.newPrimaryAllocationProfile("x", "y");
        item.setGraceDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
