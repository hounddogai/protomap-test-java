package com.acme.finance.closeops.journal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalLedgerLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        JournalLedgerLabelLengthRule rule = new JournalLedgerLabelLengthRule(3600);
        JournalLedger item = JournalLedgers.newJournalLedger("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
