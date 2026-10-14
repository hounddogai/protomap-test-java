package com.acme.finance.credit.collateral.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCollateralCycleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalCollateralCycleRequiredCodeRule rule = new SeasonalCollateralCycleRequiredCodeRule("seasonal collateral cycle needs an entry");
        SeasonalCollateralCycle item = SeasonalCollateralCycles.newSeasonalCollateralCycle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
