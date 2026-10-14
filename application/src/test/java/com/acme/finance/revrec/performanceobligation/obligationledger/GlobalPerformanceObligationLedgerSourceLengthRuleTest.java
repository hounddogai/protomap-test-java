package com.acme.finance.revrec.performanceobligation.obligationledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationLedgerSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        GlobalPerformanceObligationLedgerSourceLengthRule rule = new GlobalPerformanceObligationLedgerSourceLengthRule(16);
        GlobalPerformanceObligationLedger item = GlobalPerformanceObligationLedgers.newGlobalPerformanceObligationLedger("x", "y");
        item.setSource("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
