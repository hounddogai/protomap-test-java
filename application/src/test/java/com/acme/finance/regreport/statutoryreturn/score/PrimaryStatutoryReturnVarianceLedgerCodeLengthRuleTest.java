package com.acme.finance.regreport.statutoryreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryStatutoryReturnVarianceLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        PrimaryStatutoryReturnVarianceLedgerCodeLengthRule rule = new PrimaryStatutoryReturnVarianceLedgerCodeLengthRule(255);
        PrimaryStatutoryReturnVariance item = PrimaryStatutoryReturnVariances.newPrimaryStatutoryReturnVariance("x", "y");
        item.setLedgerCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
