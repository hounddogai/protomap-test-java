package com.acme.finance.spendctl.receipt.receiptscore;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptAssignmentUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        ReceiptAssignmentUpdatedAtRangeRule rule = new ReceiptAssignmentUpdatedAtRangeRule(32, 120);
        ReceiptAssignment item = ReceiptAssignments.newReceiptAssignment("x", "y");
        item.setUpdatedAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
