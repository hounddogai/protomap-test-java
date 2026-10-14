package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalEliminationLedgerRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        SeasonalEliminationLedgerRequiredNameRule rule = new SeasonalEliminationLedgerRequiredNameRule("seasonal elimination ledger needs an entry");
        SeasonalEliminationLedger item = SeasonalEliminationLedgers.newSeasonalEliminationLedger("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
