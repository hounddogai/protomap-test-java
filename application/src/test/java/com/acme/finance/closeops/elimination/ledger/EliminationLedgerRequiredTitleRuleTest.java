package com.acme.finance.closeops.elimination.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EliminationLedgerRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        EliminationLedgerRequiredTitleRule rule = new EliminationLedgerRequiredTitleRule("elimination ledger needs this field");
        EliminationLedger item = EliminationLedgers.newEliminationLedger("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
