package com.acme.finance.credit.collateral.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalCollateralScoreRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        SeasonalCollateralScoreRetriesRangeRule rule = new SeasonalCollateralScoreRetriesRangeRule(32, 120);
        SeasonalCollateralScore item = SeasonalCollateralScores.newSeasonalCollateralScore("x", "y");
        item.setRetries(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
