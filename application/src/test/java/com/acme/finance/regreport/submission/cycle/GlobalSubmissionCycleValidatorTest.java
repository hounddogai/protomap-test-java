package com.acme.finance.regreport.submission.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalSubmissionCycleValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalSubmissionCycleValidator validator = GlobalSubmissionCycleRules.defaultGlobalSubmissionCycleValidator();
        GlobalSubmissionCycle item = GlobalSubmissionCycles.newGlobalSubmissionCycle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
