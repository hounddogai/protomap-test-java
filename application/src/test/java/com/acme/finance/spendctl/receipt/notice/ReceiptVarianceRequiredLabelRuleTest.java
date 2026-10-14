package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptVarianceRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        ReceiptVarianceRequiredLabelRule rule = new ReceiptVarianceRequiredLabelRule("receipt variance needs this field");
        ReceiptVariance item = ReceiptVariances.newReceiptVariance("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
