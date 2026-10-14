package com.acme.finance.credit.collateral.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralBaselineExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        CollateralBaselineExternalRefLengthRule rule = new CollateralBaselineExternalRefLengthRule(86400);
        CollateralBaseline item = CollateralBaselines.newCollateralBaseline("x", "y");
        item.setExternalRef("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
