package com.acme.finance.closeops.elimination.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultEliminationVarianceUpdatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveUpdatedAt() {
        DefaultEliminationVarianceUpdatedAtRangeRule rule = new DefaultEliminationVarianceUpdatedAtRangeRule(80, 255);
        DefaultEliminationVariance item = DefaultEliminationVariances.newDefaultEliminationVariance("x", "y");
        item.setUpdatedAt(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
