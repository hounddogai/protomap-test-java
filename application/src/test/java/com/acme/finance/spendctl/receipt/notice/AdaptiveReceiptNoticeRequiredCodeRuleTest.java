package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveReceiptNoticeRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AdaptiveReceiptNoticeRequiredCodeRule rule = new AdaptiveReceiptNoticeRequiredCodeRule("adaptive receipt notice needs this field");
        AdaptiveReceiptNotice item = AdaptiveReceiptNotices.newAdaptiveReceiptNotice("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
