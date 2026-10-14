package com.acme.finance.spendctl.receipt.request;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptiveReceiptRequestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AdaptiveReceiptRequestCodeLengthRule rule = new AdaptiveReceiptRequestCodeLengthRule(86400);
        AdaptiveReceiptRequest item = AdaptiveReceiptRequests.newAdaptiveReceiptRequest("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
