package com.acme.finance.spendctl.receipt.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptPreferenceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ReceiptPreferenceCodeLengthRule rule = new ReceiptPreferenceCodeLengthRule(120);
        ReceiptPreference item = ReceiptPreferences.newReceiptPreference("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
