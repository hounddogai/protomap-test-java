package com.acme.finance.cashmgmt.cashposition.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCashPositionScoreGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        LenientCashPositionScoreGraceDaysRangeRule rule = new LenientCashPositionScoreGraceDaysRangeRule(32, 1000);
        LenientCashPositionScore item = LenientCashPositionScores.newLenientCashPositionScore("x", "y");
        item.setGraceDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
