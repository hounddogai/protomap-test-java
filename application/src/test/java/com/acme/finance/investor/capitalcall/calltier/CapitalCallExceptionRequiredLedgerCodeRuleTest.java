package com.acme.finance.investor.capitalcall.calltier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallExceptionRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        CapitalCallExceptionRequiredLedgerCodeRule rule = new CapitalCallExceptionRequiredLedgerCodeRule("capital call exception needs a value");
        CapitalCallException item = CapitalCallExceptions.newCapitalCallException("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
