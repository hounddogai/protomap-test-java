package com.acme.finance.investor.capitalcall.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientCapitalCallLedgerRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        LenientCapitalCallLedgerRequiredNameRule rule = new LenientCapitalCallLedgerRequiredNameRule("lenient capital call ledger needs this field");
        LenientCapitalCallLedger item = LenientCapitalCallLedgers.newLenientCapitalCallLedger("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
