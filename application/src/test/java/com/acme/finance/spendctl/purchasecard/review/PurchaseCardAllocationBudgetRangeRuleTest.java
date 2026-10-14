package com.acme.finance.spendctl.purchasecard.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardAllocationBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        PurchaseCardAllocationBudgetRangeRule rule = new PurchaseCardAllocationBudgetRangeRule(0.6, 4479.9);
        PurchaseCardAllocation item = PurchaseCardAllocations.newPurchaseCardAllocation("x", "y");
        item.setBudget(4481.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
