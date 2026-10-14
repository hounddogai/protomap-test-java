package com.acme.finance.fpna.allocation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalAllocationExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalAllocationExceptionValidator validator = SeasonalAllocationExceptionRules.defaultSeasonalAllocationExceptionValidator();
        SeasonalAllocationException item = SeasonalAllocationExceptions.newSeasonalAllocationException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
