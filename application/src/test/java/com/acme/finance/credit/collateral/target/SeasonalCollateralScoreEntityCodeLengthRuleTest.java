package com.acme.finance.credit.collateral.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCollateralScoreEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        SeasonalCollateralScoreEntityCodeLengthRule rule = new SeasonalCollateralScoreEntityCodeLengthRule(64);
        SeasonalCollateralScore item = SeasonalCollateralScores.newSeasonalCollateralScore("x", "y");
        item.setEntityCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
