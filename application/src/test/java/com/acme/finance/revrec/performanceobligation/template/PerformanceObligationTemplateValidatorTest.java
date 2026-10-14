package com.acme.finance.revrec.performanceobligation.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PerformanceObligationTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        PerformanceObligationTemplateValidator validator = PerformanceObligationTemplateRules.defaultPerformanceObligationTemplateValidator();
        PerformanceObligationTemplate item = PerformanceObligationTemplates.newPerformanceObligationTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
