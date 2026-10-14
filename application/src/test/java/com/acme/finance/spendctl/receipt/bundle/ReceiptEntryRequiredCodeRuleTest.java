package com.acme.finance.spendctl.receipt.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReceiptEntryRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ReceiptEntryRequiredCodeRule rule = new ReceiptEntryRequiredCodeRule("receipt entry needs a value");
        ReceiptEntry item = ReceiptEntries.newReceiptEntry("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
