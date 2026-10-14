package com.acme.finance.credit.collateral.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCollateralScoreRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        SeasonalCollateralScoreRequiredLedgerCodeRule rule = new SeasonalCollateralScoreRequiredLedgerCodeRule("seasonal collateral score needs an entry");
        SeasonalCollateralScore item = SeasonalCollateralScores.newSeasonalCollateralScore("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
