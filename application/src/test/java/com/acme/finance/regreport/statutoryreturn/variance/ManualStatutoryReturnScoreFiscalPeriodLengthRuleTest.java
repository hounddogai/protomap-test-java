package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualStatutoryReturnScoreFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        ManualStatutoryReturnScoreFiscalPeriodLengthRule rule = new ManualStatutoryReturnScoreFiscalPeriodLengthRule(255);
        ManualStatutoryReturnScore item = ManualStatutoryReturnScores.newManualStatutoryReturnScore("x", "y");
        item.setFiscalPeriod("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
