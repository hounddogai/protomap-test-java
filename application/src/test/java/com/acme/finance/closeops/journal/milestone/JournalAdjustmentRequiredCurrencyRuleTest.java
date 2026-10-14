package com.acme.finance.closeops.journal.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalAdjustmentRequiredCurrencyRuleTest {
    @Test
    void flagsABlankCurrency() {
        JournalAdjustmentRequiredCurrencyRule rule = new JournalAdjustmentRequiredCurrencyRule("journal adjustment needs an entry");
        JournalAdjustment item = JournalAdjustments.newJournalAdjustment("", "");
        item.setCurrency("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
