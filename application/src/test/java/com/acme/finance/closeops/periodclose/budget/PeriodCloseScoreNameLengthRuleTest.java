package com.acme.finance.closeops.periodclose.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseScoreNameLengthRuleTest {
    @Test
    void flagsALongName() {
        PeriodCloseScoreNameLengthRule rule = new PeriodCloseScoreNameLengthRule(255);
        PeriodCloseScore item = PeriodCloseScores.newPeriodCloseScore("x", "y");
        item.setName("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
