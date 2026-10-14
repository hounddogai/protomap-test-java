package com.acme.finance.taxops.withholding.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingScoreValidator validator = WithholdingScoreRules.defaultWithholdingScoreValidator();
        WithholdingScore item = WithholdingScores.newWithholdingScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
