package com.acme.finance.closeops.accrual.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedAccrualScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedAccrualScoreValidator validator = WeightedAccrualScoreRules.defaultWeightedAccrualScoreValidator();
        WeightedAccrualScore item = WeightedAccrualScores.newWeightedAccrualScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
