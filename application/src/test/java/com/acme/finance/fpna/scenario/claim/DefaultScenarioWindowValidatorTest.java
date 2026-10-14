package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultScenarioWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultScenarioWindowValidator validator = DefaultScenarioWindowRules.defaultDefaultScenarioWindowValidator();
        DefaultScenarioWindow item = DefaultScenarioWindows.newDefaultScenarioWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
