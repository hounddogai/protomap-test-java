package com.acme.finance.credit.collateral.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralExceptionRevisionRangeRuleTest {
    @Test
    void flagsValuesAboveRevision() {
        CollateralExceptionRevisionRangeRule rule = new CollateralExceptionRevisionRangeRule(32, 1000);
        CollateralException item = CollateralExceptions.newCollateralException("x", "y");
        item.setRevision(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
