package com.acme.finance.spendctl.receipt.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptDigestEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        ReceiptDigestEndsAtRangeRule rule = new ReceiptDigestEndsAtRangeRule(120, 255);
        ReceiptDigest item = ReceiptDigests.newReceiptDigest("x", "y");
        item.setEndsAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
