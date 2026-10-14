package com.acme.finance.credit.collateral.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralScoreNameLengthRuleTest {
    @Test
    void flagsALongName() {
        CollateralScoreNameLengthRule rule = new CollateralScoreNameLengthRule(1000);
        CollateralScore item = CollateralScores.newCollateralScore("x", "y");
        item.setName("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
