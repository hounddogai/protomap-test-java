package com.acme.finance.regreport.filing.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingLedgerRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        FilingLedgerRequiredTitleRule rule = new FilingLedgerRequiredTitleRule("filing ledger needs a value");
        FilingLedger item = FilingLedgers.newFilingLedger("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
