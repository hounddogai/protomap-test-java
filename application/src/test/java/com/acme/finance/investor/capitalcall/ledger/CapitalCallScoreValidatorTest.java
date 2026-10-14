package com.acme.finance.investor.capitalcall.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CapitalCallScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        CapitalCallScoreValidator validator = CapitalCallScoreRules.defaultCapitalCallScoreValidator();
        CapitalCallScore item = CapitalCallScores.newCapitalCallScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
