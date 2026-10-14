package com.acme.finance.credit.collateral.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralBaselineLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        CollateralBaselineLabelLengthRule rule = new CollateralBaselineLabelLengthRule(1000);
        CollateralBaseline item = CollateralBaselines.newCollateralBaseline("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
