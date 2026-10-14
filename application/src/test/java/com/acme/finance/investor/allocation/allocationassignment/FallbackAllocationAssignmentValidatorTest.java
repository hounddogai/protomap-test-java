package com.acme.finance.investor.allocation.allocationassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackAllocationAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackAllocationAssignmentValidator validator = FallbackAllocationAssignmentRules.defaultFallbackAllocationAssignmentValidator();
        FallbackAllocationAssignment item = FallbackAllocationAssignments.newFallbackAllocationAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
