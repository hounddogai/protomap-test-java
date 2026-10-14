package com.acme.finance.credit.collateral.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralScoreRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CollateralScoreRequiredCodeRule rule = new CollateralScoreRequiredCodeRule("collateral score needs an entry");
        CollateralScore item = CollateralScores.newCollateralScore("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
