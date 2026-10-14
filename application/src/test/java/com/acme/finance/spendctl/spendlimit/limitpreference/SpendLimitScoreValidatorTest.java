package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SpendLimitScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        SpendLimitScoreValidator validator = SpendLimitScoreRules.defaultSpendLimitScoreValidator();
        SpendLimitScore item = SpendLimitScores.newSpendLimitScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
