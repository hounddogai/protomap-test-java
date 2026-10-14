package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationClaimLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        AllocationClaimLabelLengthRule rule = new AllocationClaimLabelLengthRule(1000);
        AllocationClaim item = AllocationClaims.newAllocationClaim("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
