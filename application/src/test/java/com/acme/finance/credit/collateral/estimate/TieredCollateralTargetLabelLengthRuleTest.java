package com.acme.finance.credit.collateral.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredCollateralTargetLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        TieredCollateralTargetLabelLengthRule rule = new TieredCollateralTargetLabelLengthRule(255);
        TieredCollateralTarget item = TieredCollateralTargets.newTieredCollateralTarget("x", "y");
        item.setLabel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
