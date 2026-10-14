package com.acme.finance.spendctl.receipt.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptNoticeLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        ReceiptNoticeLocaleLengthRule rule = new ReceiptNoticeLocaleLengthRule(32);
        ReceiptNotice item = ReceiptNotices.newReceiptNotice("x", "y");
        item.setLocale("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
