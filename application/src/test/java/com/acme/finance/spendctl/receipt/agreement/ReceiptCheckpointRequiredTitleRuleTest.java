package com.acme.finance.spendctl.receipt.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptCheckpointRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ReceiptCheckpointRequiredTitleRule rule = new ReceiptCheckpointRequiredTitleRule("receipt checkpoint needs a value");
        ReceiptCheckpoint item = ReceiptCheckpoints.newReceiptCheckpoint("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
