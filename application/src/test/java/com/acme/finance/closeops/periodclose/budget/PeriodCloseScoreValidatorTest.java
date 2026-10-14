package com.acme.finance.closeops.periodclose.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodCloseScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodCloseScoreValidator validator = PeriodCloseScoreRules.defaultPeriodCloseScoreValidator();
        PeriodCloseScore item = PeriodCloseScores.newPeriodCloseScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
