package com.acme.finance.credit.collateral.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralExceptionTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        CollateralExceptionTitleLengthRule rule = new CollateralExceptionTitleLengthRule(80);
        CollateralException item = CollateralExceptions.newCollateralException("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
