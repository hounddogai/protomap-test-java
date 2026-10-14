package com.acme.finance.spendctl.receipt.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptBatchRequiredTimezoneRuleTest {
    @Test
    void flagsABlankTimezone() {
        ReceiptBatchRequiredTimezoneRule rule = new ReceiptBatchRequiredTimezoneRule("receipt batch needs this field");
        ReceiptBatch item = ReceiptBatches.newReceiptBatch("", "");
        item.setTimezone("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
