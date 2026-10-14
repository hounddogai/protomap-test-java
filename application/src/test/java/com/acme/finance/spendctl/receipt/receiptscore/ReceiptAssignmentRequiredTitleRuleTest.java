package com.acme.finance.spendctl.receipt.receiptscore;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptAssignmentRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ReceiptAssignmentRequiredTitleRule rule = new ReceiptAssignmentRequiredTitleRule("receipt assignment needs a value");
        ReceiptAssignment item = ReceiptAssignments.newReceiptAssignment("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
