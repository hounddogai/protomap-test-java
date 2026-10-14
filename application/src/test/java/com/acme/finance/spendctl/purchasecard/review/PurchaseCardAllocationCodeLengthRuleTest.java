package com.acme.finance.spendctl.purchasecard.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardAllocationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PurchaseCardAllocationCodeLengthRule rule = new PurchaseCardAllocationCodeLengthRule(86400);
        PurchaseCardAllocation item = PurchaseCardAllocations.newPurchaseCardAllocation("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
