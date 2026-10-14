package com.acme.finance.spendctl.receipt.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptNoticeRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        ReceiptNoticeRatioRangeRule rule = new ReceiptNoticeRatioRangeRule(7.7, 1926.9);
        ReceiptNotice item = ReceiptNotices.newReceiptNotice("x", "y");
        item.setRatio(1928.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
