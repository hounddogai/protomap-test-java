package com.acme.finance.spendctl.receipt.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptEntryRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        ReceiptEntryRateRangeRule rule = new ReceiptEntryRateRangeRule(4.4, 2247.6);
        ReceiptEntry item = ReceiptEntries.newReceiptEntry("x", "y");
        item.setRate(2249.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
