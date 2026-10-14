package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalCapitalCallLedgerCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalCapitalCallLedgerCodeLengthRule rule = new RegionalCapitalCallLedgerCodeLengthRule(86400);
        RegionalCapitalCallLedger item = RegionalCapitalCallLedgers.newRegionalCapitalCallLedger("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
