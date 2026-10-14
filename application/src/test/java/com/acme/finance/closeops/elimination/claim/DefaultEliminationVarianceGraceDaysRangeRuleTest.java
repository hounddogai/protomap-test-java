package com.acme.finance.closeops.elimination.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultEliminationVarianceGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        DefaultEliminationVarianceGraceDaysRangeRule rule = new DefaultEliminationVarianceGraceDaysRangeRule(64, 64);
        DefaultEliminationVariance item = DefaultEliminationVariances.newDefaultEliminationVariance("x", "y");
        item.setGraceDays(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
