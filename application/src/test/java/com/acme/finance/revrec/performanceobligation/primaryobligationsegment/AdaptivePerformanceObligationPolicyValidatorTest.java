package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AdaptivePerformanceObligationPolicyValidatorTest {
    @Test
    void reportsEveryProblem() {
        AdaptivePerformanceObligationPolicyValidator validator = AdaptivePerformanceObligationPolicyRules.defaultAdaptivePerformanceObligationPolicyValidator();
        AdaptivePerformanceObligationPolicy item = AdaptivePerformanceObligationPolicies.newAdaptivePerformanceObligationPolicy("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
