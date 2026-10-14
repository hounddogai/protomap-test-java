package com.acme.finance.credit.collateral.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralBaselineRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CollateralBaselineRequiredCodeRule rule = new CollateralBaselineRequiredCodeRule("collateral baseline needs a value");
        CollateralBaseline item = CollateralBaselines.newCollateralBaseline("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
