package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedPurchaseCardAssignmentLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        BatchedPurchaseCardAssignmentLimitRangeRule rule = new BatchedPurchaseCardAssignmentLimitRangeRule(16, 255);
        BatchedPurchaseCardAssignment item = BatchedPurchaseCardAssignments.newBatchedPurchaseCardAssignment("x", "y");
        item.setLimit(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
