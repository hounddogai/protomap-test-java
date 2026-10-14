package com.acme.finance.spendctl.receipt.receiptscore;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptAssignmentWeightRangeRuleTest {
    @Test
    void flagsValuesAboveWeight() {
        ReceiptAssignmentWeightRangeRule rule = new ReceiptAssignmentWeightRangeRule(9.9, 3416.5);
        ReceiptAssignment item = ReceiptAssignments.newReceiptAssignment("x", "y");
        item.setWeight(3418.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
