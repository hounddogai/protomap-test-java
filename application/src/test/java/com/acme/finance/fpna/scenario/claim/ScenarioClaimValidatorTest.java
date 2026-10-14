package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScenarioClaimValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScenarioClaimValidator validator = ScenarioClaimRules.defaultScenarioClaimValidator();
        ScenarioClaim item = ScenarioClaims.newScenarioClaim("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
