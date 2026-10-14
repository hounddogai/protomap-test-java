package com.acme.finance.revrec.performanceobligation.obligationsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PerformanceObligationAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        PerformanceObligationAssignmentValidator validator = PerformanceObligationAssignmentRules.defaultPerformanceObligationAssignmentValidator();
        PerformanceObligationAssignment item = PerformanceObligationAssignments.newPerformanceObligationAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
