package com.acme.finance.regreport.statutoryreturn.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnLedgerEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        StatutoryReturnLedgerEndsAtRangeRule rule = new StatutoryReturnLedgerEndsAtRangeRule(1000, 1000);
        StatutoryReturnLedger item = StatutoryReturnLedgers.newStatutoryReturnLedger("x", "y");
        item.setEndsAt(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
