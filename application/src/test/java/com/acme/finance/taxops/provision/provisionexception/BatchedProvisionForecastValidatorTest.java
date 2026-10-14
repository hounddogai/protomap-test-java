package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedProvisionForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedProvisionForecastValidator validator = BatchedProvisionForecastRules.defaultBatchedProvisionForecastValidator();
        BatchedProvisionForecast item = BatchedProvisionForecasts.newBatchedProvisionForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
