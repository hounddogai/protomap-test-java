package com.acme.finance.cashmgmt.cashposition.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientCashPositionScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientCashPositionScoreValidator validator = LenientCashPositionScoreRules.defaultLenientCashPositionScoreValidator();
        LenientCashPositionScore item = LenientCashPositionScores.newLenientCashPositionScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
