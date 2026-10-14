package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackCapitalCallScoreSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        FallbackCapitalCallScoreSummaryLengthRule rule = new FallbackCapitalCallScoreSummaryLengthRule(16);
        FallbackCapitalCallScore item = FallbackCapitalCallScores.newFallbackCapitalCallScore("x", "y");
        item.setSummary("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
