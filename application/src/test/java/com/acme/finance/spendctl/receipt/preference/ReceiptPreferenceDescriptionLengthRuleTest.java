package com.acme.finance.spendctl.receipt.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptPreferenceDescriptionLengthRuleTest {
    @Test
    void flagsALongDescription() {
        ReceiptPreferenceDescriptionLengthRule rule = new ReceiptPreferenceDescriptionLengthRule(80);
        ReceiptPreference item = ReceiptPreferences.newReceiptPreference("x", "y");
        item.setDescription("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setDescription("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
