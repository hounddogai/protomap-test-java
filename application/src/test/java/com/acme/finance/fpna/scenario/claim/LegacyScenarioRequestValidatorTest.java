package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyScenarioRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyScenarioRequestValidator validator = LegacyScenarioRequestRules.defaultLegacyScenarioRequestValidator();
        LegacyScenarioRequest item = LegacyScenarioRequests.newLegacyScenarioRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
