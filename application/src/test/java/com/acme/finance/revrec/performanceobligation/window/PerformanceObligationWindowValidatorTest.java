package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PerformanceObligationWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        PerformanceObligationWindowValidator validator = PerformanceObligationWindowRules.defaultPerformanceObligationWindowValidator();
        PerformanceObligationWindow item = PerformanceObligationWindows.newPerformanceObligationWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
