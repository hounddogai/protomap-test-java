package com.acme.finance.credit.collateral.collateralcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalCollateralCycleCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalCollateralCycleCodeLengthRule rule = new RegionalCollateralCycleCodeLengthRule(32);
        RegionalCollateralCycle item = RegionalCollateralCycles.newRegionalCollateralCycle("x", "y");
        item.setCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
