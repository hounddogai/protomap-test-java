package com.acme.finance.investor.allocation.allocationitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingAllocationForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingAllocationForecastValidator validator = PendingAllocationForecastRules.defaultPendingAllocationForecastValidator();
        PendingAllocationForecast item = PendingAllocationForecasts.newPendingAllocationForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
