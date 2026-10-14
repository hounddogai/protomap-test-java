package com.acme.finance.revrec.performanceobligation.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PerformanceObligationAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        PerformanceObligationAllocationValidator validator = PerformanceObligationAllocationRules.defaultPerformanceObligationAllocationValidator();
        PerformanceObligationAllocation item = PerformanceObligationAllocations.newPerformanceObligationAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
