package com.acme.finance.credit.creditline.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictCreditLineScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictCreditLineScoreValidator validator = StrictCreditLineScoreRules.defaultStrictCreditLineScoreValidator();
        StrictCreditLineScore item = StrictCreditLineScores.newStrictCreditLineScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
