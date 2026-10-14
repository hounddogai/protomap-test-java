package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationClaimBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        AllocationClaimBudgetRangeRule rule = new AllocationClaimBudgetRangeRule(2.6, 4777.7);
        AllocationClaim item = AllocationClaims.newAllocationClaim("x", "y");
        item.setBudget(4779.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
