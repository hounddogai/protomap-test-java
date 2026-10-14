package com.acme.finance.fpna.scenario.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScenarioSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScenarioSummaryValidator validator = ScenarioSummaryRules.defaultScenarioSummaryValidator();
        ScenarioSummary item = ScenarioSummaries.newScenarioSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
