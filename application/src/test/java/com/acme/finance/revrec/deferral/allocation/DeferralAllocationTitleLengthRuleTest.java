package com.acme.finance.revrec.deferral.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralAllocationTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        DeferralAllocationTitleLengthRule rule = new DeferralAllocationTitleLengthRule(16);
        DeferralAllocation item = DeferralAllocations.newDeferralAllocation("x", "y");
        item.setTitle("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
