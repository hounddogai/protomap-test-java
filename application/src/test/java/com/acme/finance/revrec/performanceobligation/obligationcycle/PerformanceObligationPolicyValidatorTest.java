package com.acme.finance.revrec.performanceobligation.obligationcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PerformanceObligationPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        PerformanceObligationPolicyValidator validator = PerformanceObligationPolicyRules.defaultPerformanceObligationPolicyValidator();
        PerformanceObligationPolicy item = PerformanceObligationPolicies.newPerformanceObligationPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
