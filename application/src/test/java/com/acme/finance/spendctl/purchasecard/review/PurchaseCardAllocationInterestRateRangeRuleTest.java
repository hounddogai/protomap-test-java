package com.acme.finance.spendctl.purchasecard.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardAllocationInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        PurchaseCardAllocationInterestRateRangeRule rule = new PurchaseCardAllocationInterestRateRangeRule(5.4, 2003.0);
        PurchaseCardAllocation item = PurchaseCardAllocations.newPurchaseCardAllocation("x", "y");
        item.setInterestRate(2004.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
