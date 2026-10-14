package com.acme.finance.spendctl.receipt.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptNoticeGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        ReceiptNoticeGraceDaysRangeRule rule = new ReceiptNoticeGraceDaysRangeRule(16, 32);
        ReceiptNotice item = ReceiptNotices.newReceiptNotice("x", "y");
        item.setGraceDays(33);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
