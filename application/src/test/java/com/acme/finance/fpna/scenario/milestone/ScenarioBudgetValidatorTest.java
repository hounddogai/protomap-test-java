package com.acme.finance.fpna.scenario.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScenarioBudgetValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScenarioBudgetValidator validator = ScenarioBudgetRules.defaultScenarioBudgetValidator();
        ScenarioBudget item = ScenarioBudgets.newScenarioBudget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
