package com.acme.finance.spendctl.purchasecard.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardAllocationAttemptsRangeRuleTest {
    @Test
    void flagsValuesAboveAttempts() {
        PurchaseCardAllocationAttemptsRangeRule rule = new PurchaseCardAllocationAttemptsRangeRule(32, 3600);
        PurchaseCardAllocation item = PurchaseCardAllocations.newPurchaseCardAllocation("x", "y");
        item.setAttempts(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
