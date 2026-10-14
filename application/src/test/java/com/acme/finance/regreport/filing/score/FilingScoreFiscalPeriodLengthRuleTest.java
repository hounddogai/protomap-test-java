package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingScoreFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        FilingScoreFiscalPeriodLengthRule rule = new FilingScoreFiscalPeriodLengthRule(86400);
        FilingScore item = FilingScores.newFilingScore("x", "y");
        item.setFiscalPeriod("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
