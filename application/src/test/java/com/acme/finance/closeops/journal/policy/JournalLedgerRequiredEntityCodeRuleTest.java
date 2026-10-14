package com.acme.finance.closeops.journal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class JournalLedgerRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        JournalLedgerRequiredEntityCodeRule rule = new JournalLedgerRequiredEntityCodeRule("journal ledger needs an entry");
        JournalLedger item = JournalLedgers.newJournalLedger("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
