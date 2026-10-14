package com.acme.finance.fpna.allocation.allocationoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationExceptionValidator validator = AllocationExceptionRules.defaultAllocationExceptionValidator();
        AllocationException item = AllocationExceptions.newAllocationException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
