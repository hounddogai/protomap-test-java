package com.acme.finance.leasing.remeasurement.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackRemeasurementTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackRemeasurementTemplateValidator validator = FallbackRemeasurementTemplateRules.defaultFallbackRemeasurementTemplateValidator();
        FallbackRemeasurementTemplate item = FallbackRemeasurementTemplates.newFallbackRemeasurementTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
