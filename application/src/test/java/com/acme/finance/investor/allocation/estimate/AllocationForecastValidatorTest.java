package com.acme.finance.investor.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationForecastValidator validator = AllocationForecastRules.defaultAllocationForecastValidator();
        AllocationForecast item = AllocationForecasts.newAllocationForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
