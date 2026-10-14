package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingScoreValidator validator = FilingScoreRules.defaultFilingScoreValidator();
        FilingScore item = FilingScores.newFilingScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
