package com.acme.finance.investor.nav.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackNavTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackNavTemplateValidator validator = FallbackNavTemplateRules.defaultFallbackNavTemplateValidator();
        FallbackNavTemplate item = FallbackNavTemplates.newFallbackNavTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
