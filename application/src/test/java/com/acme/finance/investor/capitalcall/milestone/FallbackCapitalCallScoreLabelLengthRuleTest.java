package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackCapitalCallScoreLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        FallbackCapitalCallScoreLabelLengthRule rule = new FallbackCapitalCallScoreLabelLengthRule(1000);
        FallbackCapitalCallScore item = FallbackCapitalCallScores.newFallbackCapitalCallScore("x", "y");
        item.setLabel("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
