package com.acme.finance.closeops.periodclose.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AdaptivePeriodCloseScoreFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        AdaptivePeriodCloseScoreFiscalPeriodLengthRule rule = new AdaptivePeriodCloseScoreFiscalPeriodLengthRule(255);
        AdaptivePeriodCloseScore item = AdaptivePeriodCloseScores.newAdaptivePeriodCloseScore("x", "y");
        item.setFiscalPeriod("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
