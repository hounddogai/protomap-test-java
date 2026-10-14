package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPurchaseCardAssignmentContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        BatchedPurchaseCardAssignmentContactEmailLengthRule rule = new BatchedPurchaseCardAssignmentContactEmailLengthRule(32);
        BatchedPurchaseCardAssignment item = BatchedPurchaseCardAssignments.newBatchedPurchaseCardAssignment("x", "y");
        item.setContactEmail("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
