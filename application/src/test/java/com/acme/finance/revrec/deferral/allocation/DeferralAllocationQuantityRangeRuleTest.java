package com.acme.finance.revrec.deferral.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralAllocationQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        DeferralAllocationQuantityRangeRule rule = new DeferralAllocationQuantityRangeRule(64, 86400);
        DeferralAllocation item = DeferralAllocations.newDeferralAllocation("x", "y");
        item.setQuantity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
