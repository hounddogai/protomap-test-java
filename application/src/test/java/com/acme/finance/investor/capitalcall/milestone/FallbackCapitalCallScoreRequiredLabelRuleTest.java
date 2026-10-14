package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackCapitalCallScoreRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FallbackCapitalCallScoreRequiredLabelRule rule = new FallbackCapitalCallScoreRequiredLabelRule("fallback capital call score needs an entry");
        FallbackCapitalCallScore item = FallbackCapitalCallScores.newFallbackCapitalCallScore("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
