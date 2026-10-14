package com.acme.finance.spendctl.purchasecard.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardAllocationLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        PurchaseCardAllocationLabelLengthRule rule = new PurchaseCardAllocationLabelLengthRule(1000);
        PurchaseCardAllocation item = PurchaseCardAllocations.newPurchaseCardAllocation("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
