package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class BatchedPurchaseCardAssignmentRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        BatchedPurchaseCardAssignmentRequiredCodeRule rule = new BatchedPurchaseCardAssignmentRequiredCodeRule("batched purchase card assignment needs a value");
        BatchedPurchaseCardAssignment item = BatchedPurchaseCardAssignments.newBatchedPurchaseCardAssignment("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
