package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalEliminationLedgerRequiredChecksumRuleTest {
    @Test
    void flagsABlankChecksum() {
        SeasonalEliminationLedgerRequiredChecksumRule rule = new SeasonalEliminationLedgerRequiredChecksumRule("seasonal elimination ledger needs a value");
        SeasonalEliminationLedger item = SeasonalEliminationLedgers.newSeasonalEliminationLedger("", "");
        item.setChecksum("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
