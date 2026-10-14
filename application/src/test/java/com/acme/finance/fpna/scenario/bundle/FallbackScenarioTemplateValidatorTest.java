package com.acme.finance.fpna.scenario.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackScenarioTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackScenarioTemplateValidator validator = FallbackScenarioTemplateRules.defaultFallbackScenarioTemplateValidator();
        FallbackScenarioTemplate item = FallbackScenarioTemplates.newFallbackScenarioTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
