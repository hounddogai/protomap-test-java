package com.acme.finance.closeops.journal.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalAdjustmentRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        JournalAdjustmentRequiredCountryRule rule = new JournalAdjustmentRequiredCountryRule("journal adjustment needs an entry");
        JournalAdjustment item = JournalAdjustments.newJournalAdjustment("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
