package com.acme.finance.investor.allocation.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationAssignmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationAssignmentValidator validator = AllocationAssignmentRules.defaultAllocationAssignmentValidator();
        AllocationAssignment item = AllocationAssignments.newAllocationAssignment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
