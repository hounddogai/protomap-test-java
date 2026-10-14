package com.acme.finance.spendctl.receipt.receiptagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptRecordRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        ReceiptRecordRequiredChannelRule rule = new ReceiptRecordRequiredChannelRule("receipt record needs an entry");
        ReceiptRecord item = ReceiptRecords.newReceiptRecord("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
