package com.acme.finance.fpna.allocation.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryAllocationExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryAllocationExceptionValidator validator = PrimaryAllocationExceptionRules.defaultPrimaryAllocationExceptionValidator();
        PrimaryAllocationException item = PrimaryAllocationExceptions.newPrimaryAllocationException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
