package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FallbackCapitalCallScoreCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        FallbackCapitalCallScoreCodeLengthRule rule = new FallbackCapitalCallScoreCodeLengthRule(120);
        FallbackCapitalCallScore item = FallbackCapitalCallScores.newFallbackCapitalCallScore("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
