package com.acme.finance.closeops.periodclose.closeestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalPeriodCloseBatchRatioRangeRuleTest {
    @Test
    void flagsValuesAboveRatio() {
        SeasonalPeriodCloseBatchRatioRangeRule rule = new SeasonalPeriodCloseBatchRatioRangeRule(5.5, 3754.5);
        SeasonalPeriodCloseBatch item = SeasonalPeriodCloseBatches.newSeasonalPeriodCloseBatch("x", "y");
        item.setRatio(3756.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
