package com.acme.finance.credit.collateral.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralBaselineRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CollateralBaselineRequiredLabelRule rule = new CollateralBaselineRequiredLabelRule("collateral baseline needs a value");
        CollateralBaseline item = CollateralBaselines.newCollateralBaseline("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
