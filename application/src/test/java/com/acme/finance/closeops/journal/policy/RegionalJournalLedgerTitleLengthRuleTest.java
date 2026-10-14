package com.acme.finance.closeops.journal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalJournalLedgerTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        RegionalJournalLedgerTitleLengthRule rule = new RegionalJournalLedgerTitleLengthRule(3600);
        RegionalJournalLedger item = RegionalJournalLedgers.newRegionalJournalLedger("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
