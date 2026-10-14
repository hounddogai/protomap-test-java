package com.acme.finance.credit.collateral.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCollateralScoreLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        SeasonalCollateralScoreLedgerCodeLengthRule rule = new SeasonalCollateralScoreLedgerCodeLengthRule(255);
        SeasonalCollateralScore item = SeasonalCollateralScores.newSeasonalCollateralScore("x", "y");
        item.setLedgerCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
