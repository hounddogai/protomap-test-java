package com.acme.finance.spendctl.purchasecard.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardAssignmentTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        PurchaseCardAssignmentTitleLengthRule rule = new PurchaseCardAssignmentTitleLengthRule(1000);
        PurchaseCardAssignment item = PurchaseCardAssignments.newPurchaseCardAssignment("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
