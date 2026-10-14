package com.acme.finance.credit.collateral.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCollateralCycleRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SeasonalCollateralCycleRequiredLabelRule rule = new SeasonalCollateralCycleRequiredLabelRule("seasonal collateral cycle needs an entry");
        SeasonalCollateralCycle item = SeasonalCollateralCycles.newSeasonalCollateralCycle("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
