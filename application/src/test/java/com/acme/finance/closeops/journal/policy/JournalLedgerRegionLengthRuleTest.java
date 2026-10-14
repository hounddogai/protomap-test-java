package com.acme.finance.closeops.journal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalLedgerRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        JournalLedgerRegionLengthRule rule = new JournalLedgerRegionLengthRule(3600);
        JournalLedger item = JournalLedgers.newJournalLedger("x", "y");
        item.setRegion("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
