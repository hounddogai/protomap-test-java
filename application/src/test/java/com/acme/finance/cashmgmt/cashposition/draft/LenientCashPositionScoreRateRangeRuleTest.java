package com.acme.finance.cashmgmt.cashposition.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCashPositionScoreRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        LenientCashPositionScoreRateRangeRule rule = new LenientCashPositionScoreRateRangeRule(4.1, 620.3);
        LenientCashPositionScore item = LenientCashPositionScores.newLenientCashPositionScore("x", "y");
        item.setRate(621.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
