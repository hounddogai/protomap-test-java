package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptVarianceRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ReceiptVarianceRequiredCodeRule rule = new ReceiptVarianceRequiredCodeRule("receipt variance needs an entry");
        ReceiptVariance item = ReceiptVariances.newReceiptVariance("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
