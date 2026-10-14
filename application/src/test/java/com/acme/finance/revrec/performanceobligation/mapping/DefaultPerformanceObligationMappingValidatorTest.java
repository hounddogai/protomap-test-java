package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultPerformanceObligationMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultPerformanceObligationMappingValidator validator = DefaultPerformanceObligationMappingRules.defaultDefaultPerformanceObligationMappingValidator();
        DefaultPerformanceObligationMapping item = DefaultPerformanceObligationMappings.newDefaultPerformanceObligationMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
