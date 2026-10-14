package com.acme.finance.investor.capitalcall.calltier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallExceptionLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        CapitalCallExceptionLedgerCodeLengthRule rule = new CapitalCallExceptionLedgerCodeLengthRule(255);
        CapitalCallException item = CapitalCallExceptions.newCapitalCallException("x", "y");
        item.setLedgerCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
