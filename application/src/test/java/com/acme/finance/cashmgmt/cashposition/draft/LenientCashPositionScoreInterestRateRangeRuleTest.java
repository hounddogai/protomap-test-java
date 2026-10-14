package com.acme.finance.cashmgmt.cashposition.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCashPositionScoreInterestRateRangeRuleTest {
    @Test
    void flagsValuesAboveInterestRate() {
        LenientCashPositionScoreInterestRateRangeRule rule = new LenientCashPositionScoreInterestRateRangeRule(3.6, 2059.0);
        LenientCashPositionScore item = LenientCashPositionScores.newLenientCashPositionScore("x", "y");
        item.setInterestRate(2060.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
