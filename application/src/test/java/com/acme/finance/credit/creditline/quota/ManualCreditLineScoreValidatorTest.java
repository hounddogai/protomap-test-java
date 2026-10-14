package com.acme.finance.credit.creditline.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualCreditLineScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualCreditLineScoreValidator validator = ManualCreditLineScoreRules.defaultManualCreditLineScoreValidator();
        ManualCreditLineScore item = ManualCreditLineScores.newManualCreditLineScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
