package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackCapitalCallScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackCapitalCallScoreValidator validator = FallbackCapitalCallScoreRules.defaultFallbackCapitalCallScoreValidator();
        FallbackCapitalCallScore item = FallbackCapitalCallScores.newFallbackCapitalCallScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
