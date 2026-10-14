package com.acme.finance.spendctl.purchasecard.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PurchaseCardAssignmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        PurchaseCardAssignmentCodeLengthRule rule = new PurchaseCardAssignmentCodeLengthRule(32);
        PurchaseCardAssignment item = PurchaseCardAssignments.newPurchaseCardAssignment("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
