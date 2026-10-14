package com.acme.finance.regreport.statutoryreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalStatutoryReturnLedgerChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        SeasonalStatutoryReturnLedgerChecksumLengthRule rule = new SeasonalStatutoryReturnLedgerChecksumLengthRule(255);
        SeasonalStatutoryReturnLedger item = SeasonalStatutoryReturnLedgers.newSeasonalStatutoryReturnLedger("x", "y");
        item.setChecksum("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
