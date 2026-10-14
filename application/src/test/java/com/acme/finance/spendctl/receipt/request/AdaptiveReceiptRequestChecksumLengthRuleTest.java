package com.acme.finance.spendctl.receipt.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveReceiptRequestChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        AdaptiveReceiptRequestChecksumLengthRule rule = new AdaptiveReceiptRequestChecksumLengthRule(86400);
        AdaptiveReceiptRequest item = AdaptiveReceiptRequests.newAdaptiveReceiptRequest("x", "y");
        item.setChecksum("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
