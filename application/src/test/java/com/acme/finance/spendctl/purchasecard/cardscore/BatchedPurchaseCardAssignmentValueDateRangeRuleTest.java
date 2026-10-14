package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPurchaseCardAssignmentValueDateRangeRuleTest {
    @Test
    void flagsValuesAboveValueDate() {
        BatchedPurchaseCardAssignmentValueDateRangeRule rule = new BatchedPurchaseCardAssignmentValueDateRangeRule(16, 1000);
        BatchedPurchaseCardAssignment item = BatchedPurchaseCardAssignments.newBatchedPurchaseCardAssignment("x", "y");
        item.setValueDate(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
