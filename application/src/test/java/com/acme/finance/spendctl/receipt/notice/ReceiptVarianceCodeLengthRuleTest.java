package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptVarianceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ReceiptVarianceCodeLengthRule rule = new ReceiptVarianceCodeLengthRule(80);
        ReceiptVariance item = ReceiptVariances.newReceiptVariance("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
