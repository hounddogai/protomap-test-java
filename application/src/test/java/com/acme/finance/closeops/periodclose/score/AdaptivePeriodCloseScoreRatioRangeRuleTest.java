package com.acme.finance.closeops.periodclose.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptivePeriodCloseScoreRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        AdaptivePeriodCloseScoreRatioRangeRule rule = new AdaptivePeriodCloseScoreRatioRangeRule(4.0, 368.6);
        AdaptivePeriodCloseScore item = AdaptivePeriodCloseScores.newAdaptivePeriodCloseScore("x", "y");
        item.setRatio(370.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
