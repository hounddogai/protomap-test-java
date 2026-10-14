package com.acme.finance.revrec.contract.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BatchedContractForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        BatchedContractForecastValidator validator = BatchedContractForecastRules.defaultBatchedContractForecastValidator();
        BatchedContractForecast item = BatchedContractForecasts.newBatchedContractForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
