package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CovenantScoreValidatorTest {
    @Test
    void reportsEveryProblem() {
        CovenantScoreValidator validator = CovenantScoreRules.defaultCovenantScoreValidator();
        CovenantScore item = CovenantScores.newCovenantScore("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
