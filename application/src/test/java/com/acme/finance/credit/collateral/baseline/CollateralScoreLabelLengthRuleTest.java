package com.acme.finance.credit.collateral.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralScoreLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CollateralScoreLabelLengthRule rule = new CollateralScoreLabelLengthRule(80);
        CollateralScore item = CollateralScores.newCollateralScore("x", "y");
        item.setLabel("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
