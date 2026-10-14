package com.acme.finance.investor.allocation.pendingallocationadjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedAllocationAdjustmentPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        CappedAllocationAdjustmentPrincipalRangeRule rule = new CappedAllocationAdjustmentPrincipalRangeRule(5.7, 3952.2);
        CappedAllocationAdjustment item = CappedAllocationAdjustments.newCappedAllocationAdjustment("x", "y");
        item.setPrincipal(3953.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
