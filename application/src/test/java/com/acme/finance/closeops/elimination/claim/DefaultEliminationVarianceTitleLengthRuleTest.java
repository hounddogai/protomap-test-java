package com.acme.finance.closeops.elimination.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultEliminationVarianceTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        DefaultEliminationVarianceTitleLengthRule rule = new DefaultEliminationVarianceTitleLengthRule(80);
        DefaultEliminationVariance item = DefaultEliminationVariances.newDefaultEliminationVariance("x", "y");
        item.setTitle("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
