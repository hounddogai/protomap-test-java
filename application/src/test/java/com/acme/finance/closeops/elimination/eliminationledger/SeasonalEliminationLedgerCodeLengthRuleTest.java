package com.acme.finance.closeops.elimination.eliminationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalEliminationLedgerCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SeasonalEliminationLedgerCodeLengthRule rule = new SeasonalEliminationLedgerCodeLengthRule(1000);
        SeasonalEliminationLedger item = SeasonalEliminationLedgers.newSeasonalEliminationLedger("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
