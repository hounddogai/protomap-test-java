package com.acme.finance.credit.collateral.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralExceptionLocaleLengthRuleTest {
    @Test
    void flagsALongLocale() {
        CollateralExceptionLocaleLengthRule rule = new CollateralExceptionLocaleLengthRule(16);
        CollateralException item = CollateralExceptions.newCollateralException("x", "y");
        item.setLocale("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLocale("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
