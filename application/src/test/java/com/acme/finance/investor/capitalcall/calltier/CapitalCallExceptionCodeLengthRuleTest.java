package com.acme.finance.investor.capitalcall.calltier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallExceptionCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CapitalCallExceptionCodeLengthRule rule = new CapitalCallExceptionCodeLengthRule(86400);
        CapitalCallException item = CapitalCallExceptions.newCapitalCallException("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
