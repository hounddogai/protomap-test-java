package com.acme.finance.investor.capitalcall.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientCapitalCallLedgerCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LenientCapitalCallLedgerCodeLengthRule rule = new LenientCapitalCallLedgerCodeLengthRule(255);
        LenientCapitalCallLedger item = LenientCapitalCallLedgers.newLenientCapitalCallLedger("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
