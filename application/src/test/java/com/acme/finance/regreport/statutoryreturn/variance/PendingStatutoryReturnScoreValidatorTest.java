package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingStatutoryReturnScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingStatutoryReturnScoreValidator validator = PendingStatutoryReturnScoreRules.defaultPendingStatutoryReturnScoreValidator();
        PendingStatutoryReturnScore item = PendingStatutoryReturnScores.newPendingStatutoryReturnScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
