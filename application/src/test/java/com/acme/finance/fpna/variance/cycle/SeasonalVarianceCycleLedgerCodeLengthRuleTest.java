package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalVarianceCycleLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        SeasonalVarianceCycleLedgerCodeLengthRule rule = new SeasonalVarianceCycleLedgerCodeLengthRule(32);
        SeasonalVarianceCycle item = SeasonalVarianceCycles.newSeasonalVarianceCycle("x", "y");
        item.setLedgerCode("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
