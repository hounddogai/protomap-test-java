package com.acme.finance.credit.collateral.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralCycleRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CollateralCycleRequiredNameRule rule = new CollateralCycleRequiredNameRule("collateral cycle needs this field");
        CollateralCycle item = CollateralCycles.newCollateralCycle("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
