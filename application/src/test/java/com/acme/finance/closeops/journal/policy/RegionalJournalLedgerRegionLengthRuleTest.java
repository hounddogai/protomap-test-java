package com.acme.finance.closeops.journal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalJournalLedgerRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        RegionalJournalLedgerRegionLengthRule rule = new RegionalJournalLedgerRegionLengthRule(32);
        RegionalJournalLedger item = RegionalJournalLedgers.newRegionalJournalLedger("x", "y");
        item.setRegion("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
