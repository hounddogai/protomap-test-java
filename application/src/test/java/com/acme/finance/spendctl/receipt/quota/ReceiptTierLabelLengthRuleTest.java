package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptTierLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        ReceiptTierLabelLengthRule rule = new ReceiptTierLabelLengthRule(64);
        ReceiptTier item = ReceiptTiers.newReceiptTier("x", "y");
        item.setLabel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
