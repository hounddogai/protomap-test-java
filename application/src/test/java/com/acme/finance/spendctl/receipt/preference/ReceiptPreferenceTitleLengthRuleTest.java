package com.acme.finance.spendctl.receipt.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptPreferenceTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ReceiptPreferenceTitleLengthRule rule = new ReceiptPreferenceTitleLengthRule(3600);
        ReceiptPreference item = ReceiptPreferences.newReceiptPreference("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
