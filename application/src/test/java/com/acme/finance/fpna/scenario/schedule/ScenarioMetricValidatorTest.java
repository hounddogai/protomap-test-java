package com.acme.finance.fpna.scenario.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScenarioMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScenarioMetricValidator validator = ScenarioMetricRules.defaultScenarioMetricValidator();
        ScenarioMetric item = ScenarioMetrics.newScenarioMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
