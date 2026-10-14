package com.acme.finance.closeops.elimination.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultEliminationVarianceCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        DefaultEliminationVarianceCodeLengthRule rule = new DefaultEliminationVarianceCodeLengthRule(120);
        DefaultEliminationVariance item = DefaultEliminationVariances.newDefaultEliminationVariance("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
