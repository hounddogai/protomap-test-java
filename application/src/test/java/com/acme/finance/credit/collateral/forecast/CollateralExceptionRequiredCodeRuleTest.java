package com.acme.finance.credit.collateral.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CollateralExceptionRequiredCodeRule rule = new CollateralExceptionRequiredCodeRule("collateral exception needs this field");
        CollateralException item = CollateralExceptions.newCollateralException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
