package com.acme.finance.investor.capitalcall.calltier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallExceptionQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        CapitalCallExceptionQuantityRangeRule rule = new CapitalCallExceptionQuantityRangeRule(1000, 86400);
        CapitalCallException item = CapitalCallExceptions.newCapitalCallException("x", "y");
        item.setQuantity(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
