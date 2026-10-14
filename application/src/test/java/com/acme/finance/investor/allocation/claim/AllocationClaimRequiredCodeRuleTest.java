package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AllocationClaimRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AllocationClaimRequiredCodeRule rule = new AllocationClaimRequiredCodeRule("allocation claim needs a value");
        AllocationClaim item = AllocationClaims.newAllocationClaim("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
