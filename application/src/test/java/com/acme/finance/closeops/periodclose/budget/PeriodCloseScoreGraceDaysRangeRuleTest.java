package com.acme.finance.closeops.periodclose.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseScoreGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        PeriodCloseScoreGraceDaysRangeRule rule = new PeriodCloseScoreGraceDaysRangeRule(86400, 86400);
        PeriodCloseScore item = PeriodCloseScores.newPeriodCloseScore("x", "y");
        item.setGraceDays(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
