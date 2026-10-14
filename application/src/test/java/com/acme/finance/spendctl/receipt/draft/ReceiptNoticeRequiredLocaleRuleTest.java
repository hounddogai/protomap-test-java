package com.acme.finance.spendctl.receipt.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptNoticeRequiredLocaleRuleTest {
    @Test
    void flagsABlankLocale() {
        ReceiptNoticeRequiredLocaleRule rule = new ReceiptNoticeRequiredLocaleRule("receipt notice needs a value");
        ReceiptNotice item = ReceiptNotices.newReceiptNotice("", "");
        item.setLocale("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
