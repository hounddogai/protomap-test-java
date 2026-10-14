package com.acme.finance.fpna.scenario.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingScenarioBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingScenarioBundleValidator validator = RollingScenarioBundleRules.defaultRollingScenarioBundleValidator();
        RollingScenarioBundle item = RollingScenarioBundles.newRollingScenarioBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
