package com.acme.finance.revrec.deferral.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DeferralAllocationCodeLengthRule rule = new DeferralAllocationCodeLengthRule(64);
        DeferralAllocation item = DeferralAllocations.newDeferralAllocation("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
