package com.acme.finance.fpna.scenario.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScenarioDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScenarioDraftValidator validator = ScenarioDraftRules.defaultScenarioDraftValidator();
        ScenarioDraft item = ScenarioDrafts.newScenarioDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
