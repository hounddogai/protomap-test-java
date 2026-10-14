package com.acme.finance.credit.collateral.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalCollateralTargetNameLengthRuleTest {
    @Test
    void flagsALongName() {
        RegionalCollateralTargetNameLengthRule rule = new RegionalCollateralTargetNameLengthRule(32);
        RegionalCollateralTarget item = RegionalCollateralTargets.newRegionalCollateralTarget("x", "y");
        item.setName("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
