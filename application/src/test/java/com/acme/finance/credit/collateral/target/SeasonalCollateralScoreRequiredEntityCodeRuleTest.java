package com.acme.finance.credit.collateral.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCollateralScoreRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        SeasonalCollateralScoreRequiredEntityCodeRule rule = new SeasonalCollateralScoreRequiredEntityCodeRule("seasonal collateral score needs a value");
        SeasonalCollateralScore item = SeasonalCollateralScores.newSeasonalCollateralScore("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
