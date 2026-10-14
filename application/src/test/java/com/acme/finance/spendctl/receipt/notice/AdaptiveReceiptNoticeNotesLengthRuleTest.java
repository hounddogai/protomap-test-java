package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveReceiptNoticeNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        AdaptiveReceiptNoticeNotesLengthRule rule = new AdaptiveReceiptNoticeNotesLengthRule(255);
        AdaptiveReceiptNotice item = AdaptiveReceiptNotices.newAdaptiveReceiptNotice("x", "y");
        item.setNotes("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
