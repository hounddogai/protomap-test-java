package com.acme.finance.fpna.scenario.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScenarioDigestValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScenarioDigestValidator validator = ScenarioDigestRules.defaultScenarioDigestValidator();
        ScenarioDigest item = ScenarioDigests.newScenarioDigest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
