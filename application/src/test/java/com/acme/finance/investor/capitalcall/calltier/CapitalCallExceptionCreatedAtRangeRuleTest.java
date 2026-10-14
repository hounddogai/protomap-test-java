package com.acme.finance.investor.capitalcall.calltier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallExceptionCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        CapitalCallExceptionCreatedAtRangeRule rule = new CapitalCallExceptionCreatedAtRangeRule(64, 64);
        CapitalCallException item = CapitalCallExceptions.newCapitalCallException("x", "y");
        item.setCreatedAt(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
