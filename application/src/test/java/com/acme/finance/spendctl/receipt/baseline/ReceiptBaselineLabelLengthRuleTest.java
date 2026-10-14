package com.acme.finance.spendctl.receipt.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptBaselineLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ReceiptBaselineLabelLengthRule rule = new ReceiptBaselineLabelLengthRule(120);
        ReceiptBaseline item = ReceiptBaselines.newReceiptBaseline("x", "y");
        item.setLabel("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
