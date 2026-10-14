package com.acme.finance.spendctl.receipt.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptEntryCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        ReceiptEntryCreatedAtRangeRule rule = new ReceiptEntryCreatedAtRangeRule(32, 3600);
        ReceiptEntry item = ReceiptEntries.newReceiptEntry("x", "y");
        item.setCreatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
