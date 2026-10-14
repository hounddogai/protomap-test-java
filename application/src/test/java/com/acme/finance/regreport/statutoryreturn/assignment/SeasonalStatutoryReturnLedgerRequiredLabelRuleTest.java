package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalStatutoryReturnLedgerRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SeasonalStatutoryReturnLedgerRequiredLabelRule rule = new SeasonalStatutoryReturnLedgerRequiredLabelRule("seasonal statutory return ledger needs this field");
        SeasonalStatutoryReturnLedger item = SeasonalStatutoryReturnLedgers.newSeasonalStatutoryReturnLedger("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
