package com.acme.finance.investor.capitalcall.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallRuleLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        CapitalCallRuleLedgerCodeLengthRule rule = new CapitalCallRuleLedgerCodeLengthRule(120);
        CapitalCallRule item = CapitalCallRules.newCapitalCallRule("x", "y");
        item.setLedgerCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
