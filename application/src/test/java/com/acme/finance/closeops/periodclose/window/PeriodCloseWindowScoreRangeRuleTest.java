package com.acme.finance.closeops.periodclose.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PeriodCloseWindowScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        PeriodCloseWindowScoreRangeRule rule = new PeriodCloseWindowScoreRangeRule(6.2, 1099.2);
        PeriodCloseWindow item = PeriodCloseWindows.newPeriodCloseWindow("x", "y");
        item.setScore(1100.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
