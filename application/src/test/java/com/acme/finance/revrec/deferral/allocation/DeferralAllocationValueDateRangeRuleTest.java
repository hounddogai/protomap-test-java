package com.acme.finance.revrec.deferral.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralAllocationValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        DeferralAllocationValueDateRangeRule rule = new DeferralAllocationValueDateRangeRule(80, 255);
        DeferralAllocation item = DeferralAllocations.newDeferralAllocation("x", "y");
        item.setValueDate(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
