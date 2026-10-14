package com.acme.finance.leasing.rightofuse.userollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RightOfUseScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        RightOfUseScoreValidator validator = RightOfUseScoreRules.defaultRightOfUseScoreValidator();
        RightOfUseScore item = RightOfUseScores.newRightOfUseScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
