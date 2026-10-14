package com.acme.finance.spendctl.receipt.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptEntryRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        ReceiptEntryRequiredCurrencyRule rule = new ReceiptEntryRequiredCurrencyRule("receipt entry needs an entry");
        ReceiptEntry item = ReceiptEntries.newReceiptEntry("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
