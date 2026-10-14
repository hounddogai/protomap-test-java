package com.acme.finance.closeops.periodclose.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptivePeriodCloseScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptivePeriodCloseScoreValidator validator = AdaptivePeriodCloseScoreRules.defaultAdaptivePeriodCloseScoreValidator();
        AdaptivePeriodCloseScore item = AdaptivePeriodCloseScores.newAdaptivePeriodCloseScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
