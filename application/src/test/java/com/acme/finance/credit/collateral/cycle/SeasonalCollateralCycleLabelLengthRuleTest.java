package com.acme.finance.credit.collateral.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCollateralCycleLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        SeasonalCollateralCycleLabelLengthRule rule = new SeasonalCollateralCycleLabelLengthRule(1000);
        SeasonalCollateralCycle item = SeasonalCollateralCycles.newSeasonalCollateralCycle("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
