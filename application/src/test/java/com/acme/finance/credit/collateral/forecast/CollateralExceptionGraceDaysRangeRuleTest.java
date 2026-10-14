package com.acme.finance.credit.collateral.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralExceptionGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        CollateralExceptionGraceDaysRangeRule rule = new CollateralExceptionGraceDaysRangeRule(3600, 86400);
        CollateralException item = CollateralExceptions.newCollateralException("x", "y");
        item.setGraceDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
