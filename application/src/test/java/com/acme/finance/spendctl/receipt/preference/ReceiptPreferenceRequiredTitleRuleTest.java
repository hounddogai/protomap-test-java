package com.acme.finance.spendctl.receipt.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptPreferenceRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ReceiptPreferenceRequiredTitleRule rule = new ReceiptPreferenceRequiredTitleRule("receipt preference needs this field");
        ReceiptPreference item = ReceiptPreferences.newReceiptPreference("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
