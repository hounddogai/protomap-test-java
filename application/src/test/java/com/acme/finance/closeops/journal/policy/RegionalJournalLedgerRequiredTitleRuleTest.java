package com.acme.finance.closeops.journal.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalJournalLedgerRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RegionalJournalLedgerRequiredTitleRule rule = new RegionalJournalLedgerRequiredTitleRule("regional journal ledger needs a value");
        RegionalJournalLedger item = RegionalJournalLedgers.newRegionalJournalLedger("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
