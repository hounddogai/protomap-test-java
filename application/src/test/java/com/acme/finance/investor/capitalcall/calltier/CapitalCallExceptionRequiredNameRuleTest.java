package com.acme.finance.investor.capitalcall.calltier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallExceptionRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CapitalCallExceptionRequiredNameRule rule = new CapitalCallExceptionRequiredNameRule("capital call exception needs a value");
        CapitalCallException item = CapitalCallExceptions.newCapitalCallException("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
