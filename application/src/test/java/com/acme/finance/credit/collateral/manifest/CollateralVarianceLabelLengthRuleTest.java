package com.acme.finance.credit.collateral.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralVarianceLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CollateralVarianceLabelLengthRule rule = new CollateralVarianceLabelLengthRule(86400);
        CollateralVariance item = CollateralVariances.newCollateralVariance("x", "y");
        item.setLabel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
